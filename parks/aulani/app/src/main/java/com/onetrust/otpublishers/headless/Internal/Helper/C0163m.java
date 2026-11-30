package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Internal.Helper.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class C0163m {
    public final Context a;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.e b;
    public final com.onetrust.otpublishers.headless.Internal.Preferences.g c;
    public final com.onetrust.otpublishers.headless.Internal.Models.d d;
    public JSONArray f;
    public JSONArray g;
    public boolean h;
    public final C0167q i = new C0167q();
    public boolean e = false;

    public C0163m(Context context) {
        this.a = context;
        this.b = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        this.c = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        this.d = new com.onetrust.otpublishers.headless.Internal.Models.d(context);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0287  */
    /* JADX WARN: Code duplicated, block: B:104:0x02b0 A[Catch: Exception -> 0x0302, TryCatch #28 {Exception -> 0x0302, blocks: (B:102:0x02a3, B:104:0x02b0, B:106:0x02c0, B:108:0x02cc, B:107:0x02c5, B:110:0x02d5, B:112:0x02dd, B:114:0x02ed, B:116:0x02f9, B:115:0x02f2), top: B:462:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02c0 A[Catch: Exception -> 0x0302, TryCatch #28 {Exception -> 0x0302, blocks: (B:102:0x02a3, B:104:0x02b0, B:106:0x02c0, B:108:0x02cc, B:107:0x02c5, B:110:0x02d5, B:112:0x02dd, B:114:0x02ed, B:116:0x02f9, B:115:0x02f2), top: B:462:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02c5 A[Catch: Exception -> 0x0302, TryCatch #28 {Exception -> 0x0302, blocks: (B:102:0x02a3, B:104:0x02b0, B:106:0x02c0, B:108:0x02cc, B:107:0x02c5, B:110:0x02d5, B:112:0x02dd, B:114:0x02ed, B:116:0x02f9, B:115:0x02f2), top: B:462:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02d5 A[Catch: Exception -> 0x0302, TryCatch #28 {Exception -> 0x0302, blocks: (B:102:0x02a3, B:104:0x02b0, B:106:0x02c0, B:108:0x02cc, B:107:0x02c5, B:110:0x02d5, B:112:0x02dd, B:114:0x02ed, B:116:0x02f9, B:115:0x02f2), top: B:462:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02ed A[Catch: Exception -> 0x0302, TryCatch #28 {Exception -> 0x0302, blocks: (B:102:0x02a3, B:104:0x02b0, B:106:0x02c0, B:108:0x02cc, B:107:0x02c5, B:110:0x02d5, B:112:0x02dd, B:114:0x02ed, B:116:0x02f9, B:115:0x02f2), top: B:462:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02f2 A[Catch: Exception -> 0x0302, TryCatch #28 {Exception -> 0x0302, blocks: (B:102:0x02a3, B:104:0x02b0, B:106:0x02c0, B:108:0x02cc, B:107:0x02c5, B:110:0x02d5, B:112:0x02dd, B:114:0x02ed, B:116:0x02f9, B:115:0x02f2), top: B:462:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0318  */
    /* JADX WARN: Code duplicated, block: B:133:0x043e A[Catch: JSONException -> 0x047a, TryCatch #2 {JSONException -> 0x047a, blocks: (B:131:0x035f, B:133:0x043e, B:134:0x0445, B:140:0x046a, B:139:0x0456, B:136:0x044d), top: B:411:0x035f, inners: #20 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0489  */
    /* JADX WARN: Code duplicated, block: B:147:0x048e  */
    /* JADX WARN: Code duplicated, block: B:152:0x04b9 A[Catch: JSONException -> 0x04c1, TRY_LEAVE, TryCatch #0 {JSONException -> 0x04c1, blocks: (B:150:0x04b3, B:152:0x04b9), top: B:407:0x04b3 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x04d9 A[Catch: JSONException -> 0x0691, TryCatch #17 {JSONException -> 0x0691, blocks: (B:157:0x04ce, B:159:0x04d9, B:161:0x04e3), top: B:440:0x04ce }] */
    /* JADX WARN: Code duplicated, block: B:161:0x04e3 A[Catch: JSONException -> 0x0691, TRY_LEAVE, TryCatch #17 {JSONException -> 0x0691, blocks: (B:157:0x04ce, B:159:0x04d9, B:161:0x04e3), top: B:440:0x04ce }] */
    /* JADX WARN: Code duplicated, block: B:165:0x04f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x04fb A[Catch: JSONException -> 0x067c, TRY_LEAVE, TryCatch #4 {JSONException -> 0x067c, blocks: (B:163:0x04ec, B:166:0x04fb), top: B:415:0x04ec }] */
    /* JADX WARN: Code duplicated, block: B:173:0x051c  */
    /* JADX WARN: Code duplicated, block: B:195:0x057e  */
    /* JADX WARN: Code duplicated, block: B:203:0x059e A[Catch: JSONException -> 0x0678, TryCatch #7 {JSONException -> 0x0678, blocks: (B:180:0x053e, B:209:0x05c7, B:211:0x05d8, B:213:0x05e4, B:219:0x05f7, B:220:0x0604, B:222:0x060c, B:224:0x061a, B:196:0x0580, B:200:0x0596, B:204:0x05a4, B:206:0x05b8, B:203:0x059e), top: B:421:0x04f7 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x05b8 A[Catch: JSONException -> 0x0678, TryCatch #7 {JSONException -> 0x0678, blocks: (B:180:0x053e, B:209:0x05c7, B:211:0x05d8, B:213:0x05e4, B:219:0x05f7, B:220:0x0604, B:222:0x060c, B:224:0x061a, B:196:0x0580, B:200:0x0596, B:204:0x05a4, B:206:0x05b8, B:203:0x059e), top: B:421:0x04f7 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:211:0x05d8 A[Catch: JSONException -> 0x0678, TryCatch #7 {JSONException -> 0x0678, blocks: (B:180:0x053e, B:209:0x05c7, B:211:0x05d8, B:213:0x05e4, B:219:0x05f7, B:220:0x0604, B:222:0x060c, B:224:0x061a, B:196:0x0580, B:200:0x0596, B:204:0x05a4, B:206:0x05b8, B:203:0x059e), top: B:421:0x04f7 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x05e4 A[Catch: JSONException -> 0x0678, TryCatch #7 {JSONException -> 0x0678, blocks: (B:180:0x053e, B:209:0x05c7, B:211:0x05d8, B:213:0x05e4, B:219:0x05f7, B:220:0x0604, B:222:0x060c, B:224:0x061a, B:196:0x0580, B:200:0x0596, B:204:0x05a4, B:206:0x05b8, B:203:0x059e), top: B:421:0x04f7 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x05ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x05f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:222:0x060c A[Catch: JSONException -> 0x0678, TryCatch #7 {JSONException -> 0x0678, blocks: (B:180:0x053e, B:209:0x05c7, B:211:0x05d8, B:213:0x05e4, B:219:0x05f7, B:220:0x0604, B:222:0x060c, B:224:0x061a, B:196:0x0580, B:200:0x0596, B:204:0x05a4, B:206:0x05b8, B:203:0x059e), top: B:421:0x04f7 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x061a A[Catch: JSONException -> 0x0678, TRY_LEAVE, TryCatch #7 {JSONException -> 0x0678, blocks: (B:180:0x053e, B:209:0x05c7, B:211:0x05d8, B:213:0x05e4, B:219:0x05f7, B:220:0x0604, B:222:0x060c, B:224:0x061a, B:196:0x0580, B:200:0x0596, B:204:0x05a4, B:206:0x05b8, B:203:0x059e), top: B:421:0x04f7 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x063d  */
    /* JADX WARN: Code duplicated, block: B:242:0x0680  */
    /* JADX WARN: Code duplicated, block: B:248:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:255:0x06d8 A[Catch: JSONException -> 0x0724, TRY_LEAVE, TryCatch #11 {JSONException -> 0x0724, blocks: (B:253:0x06d2, B:255:0x06d8), top: B:429:0x06d2 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x0707  */
    /* JADX WARN: Code duplicated, block: B:261:0x070f A[Catch: JSONException -> 0x0722, TRY_LEAVE, TryCatch #9 {JSONException -> 0x0722, blocks: (B:257:0x06de, B:259:0x0709, B:261:0x070f), top: B:425:0x06de }] */
    /* JADX WARN: Code duplicated, block: B:266:0x071d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x0750 A[Catch: JSONException -> 0x0758, TRY_LEAVE, TryCatch #23 {JSONException -> 0x0758, blocks: (B:277:0x074a, B:279:0x0750), top: B:452:0x074a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:288:0x0784  */
    /* JADX WARN: Code duplicated, block: B:291:0x07b4 A[Catch: MalformedURLException | JSONException -> 0x07d1, TRY_LEAVE, TryCatch #24 {MalformedURLException | JSONException -> 0x07d1, blocks: (B:286:0x077a, B:289:0x0786, B:291:0x07b4), top: B:454:0x077a }] */
    /* JADX WARN: Code duplicated, block: B:294:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:302:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:307:0x07f3 A[Catch: JSONException -> 0x0819, TryCatch #13 {JSONException -> 0x0819, blocks: (B:305:0x07e8, B:307:0x07f3, B:309:0x07ff, B:311:0x0809, B:312:0x080e), top: B:433:0x07e8 }] */
    /* JADX WARN: Code duplicated, block: B:309:0x07ff A[Catch: JSONException -> 0x0819, TryCatch #13 {JSONException -> 0x0819, blocks: (B:305:0x07e8, B:307:0x07f3, B:309:0x07ff, B:311:0x0809, B:312:0x080e), top: B:433:0x07e8 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x0809 A[Catch: JSONException -> 0x0819, TryCatch #13 {JSONException -> 0x0819, blocks: (B:305:0x07e8, B:307:0x07f3, B:309:0x07ff, B:311:0x0809, B:312:0x080e), top: B:433:0x07e8 }] */
    /* JADX WARN: Code duplicated, block: B:312:0x080e A[Catch: JSONException -> 0x0819, TRY_LEAVE, TryCatch #13 {JSONException -> 0x0819, blocks: (B:305:0x07e8, B:307:0x07f3, B:309:0x07ff, B:311:0x0809, B:312:0x080e), top: B:433:0x07e8 }] */
    /* JADX WARN: Code duplicated, block: B:314:0x0817  */
    /* JADX WARN: Code duplicated, block: B:317:0x0825  */
    /* JADX WARN: Code duplicated, block: B:322:0x0836 A[Catch: JSONException -> 0x083e, TRY_LEAVE, TryCatch #5 {JSONException -> 0x083e, blocks: (B:320:0x0830, B:322:0x0836), top: B:417:0x0830 }] */
    /* JADX WARN: Code duplicated, block: B:328:0x0867  */
    /* JADX WARN: Code duplicated, block: B:331:0x0876  */
    /* JADX WARN: Code duplicated, block: B:333:0x0891 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:334:0x0893  */
    /* JADX WARN: Code duplicated, block: B:335:0x0899  */
    /* JADX WARN: Code duplicated, block: B:338:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:339:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:341:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:342:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:345:0x0902  */
    /* JADX WARN: Code duplicated, block: B:348:0x0925  */
    /* JADX WARN: Code duplicated, block: B:351:0x092c  */
    /* JADX WARN: Code duplicated, block: B:352:0x092e  */
    /* JADX WARN: Code duplicated, block: B:355:0x093e  */
    /* JADX WARN: Code duplicated, block: B:358:0x0950  */
    /* JADX WARN: Code duplicated, block: B:360:0x0958  */
    /* JADX WARN: Code duplicated, block: B:363:0x097a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:364:0x097c  */
    /* JADX WARN: Code duplicated, block: B:365:0x0982  */
    /* JADX WARN: Code duplicated, block: B:368:0x0993  */
    /* JADX WARN: Code duplicated, block: B:369:0x09af  */
    /* JADX WARN: Code duplicated, block: B:371:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:372:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:375:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:378:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:379:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:37:0x010c  */
    /* JADX WARN: Code duplicated, block: B:382:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:383:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:387:0x0a05 A[Catch: JSONException -> 0x0a1c, TryCatch #16 {JSONException -> 0x0a1c, blocks: (B:385:0x09fa, B:387:0x0a05, B:389:0x0a11), top: B:438:0x09fa }] */
    /* JADX WARN: Code duplicated, block: B:395:0x0a5b  */
    /* JADX WARN: Code duplicated, block: B:401:0x0a7f  */
    /* JADX WARN: Code duplicated, block: B:402:0x0a81  */
    /* JADX WARN: Code duplicated, block: B:405:0x0a93  */
    /* JADX WARN: Code duplicated, block: B:407:0x04b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x0830 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x0501 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x07e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x0593 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x0643 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x044d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x0189 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x074a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x077a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x017e A[Catch: Exception -> 0x032f, TRY_LEAVE, TryCatch #1 {Exception -> 0x032f, blocks: (B:52:0x0175, B:54:0x017e), top: B:409:0x0175 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01a0 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a5 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c0 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01d2 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01d7 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01eb A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01f0 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0203 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0211 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0216 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:82:0x022a A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:83:0x022f A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:87:0x023f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0251 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0264 A[Catch: Exception -> 0x0304, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:96:0x027a A[Catch: Exception -> 0x0304, TRY_LEAVE, TryCatch #27 {Exception -> 0x0304, blocks: (B:58:0x019c, B:60:0x01a0, B:62:0x01ac, B:64:0x01c0, B:66:0x01d2, B:68:0x01de, B:70:0x01eb, B:72:0x01f7, B:74:0x01fd, B:76:0x0203, B:78:0x0211, B:80:0x021d, B:82:0x022a, B:84:0x0236, B:83:0x022f, B:79:0x0216, B:88:0x0245, B:90:0x0251, B:92:0x025b, B:94:0x0269, B:96:0x027a, B:93:0x0264, B:71:0x01f0, B:67:0x01d7, B:61:0x01a5), top: B:460:0x019c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v188 */
    /* JADX WARN: Type inference failed for: r0v63, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r0v71, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r0v73, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r16v34 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r4v44, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r6v15, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r7v24, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r8v27, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    public final boolean a(String str, OTCallback oTCallback, OTResponse oTResponse, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z) {
        String str2;
        char c;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String str3;
        String str4;
        int i;
        JSONObject jSONObject;
        String string;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.a aVarB;
        Context context;
        ?? r9;
        String str5;
        String str6;
        String str7;
        ?? r10;
        JSONObject jSONObjectE;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject2;
        String str8;
        boolean zA;
        boolean z2;
        String str9;
        String strB;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.c cVarB;
        String str10;
        ?? r20;
        String string2;
        com.onetrust.otpublishers.headless.Internal.Network.c cVar;
        String proxyDomainURLString;
        OTResponse oTResponse2;
        OTCallback c0162l;
        ?? r21;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        ?? r5;
        JSONObject jSONObject5;
        String string3;
        com.onetrust.otpublishers.headless.UI.TVUI.datautils.b bVarB;
        String str11;
        String str12;
        String str13;
        ?? r11;
        String str14;
        String str15;
        String str16;
        boolean z3;
        JSONObject jSONObject6;
        Context context2;
        ?? sharedPreferences;
        boolean z4;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
        String string4;
        long j;
        boolean z6;
        String strOptString;
        String string5;
        ?? r12;
        JSONObject jSONObject7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4;
        Context context3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5;
        ?? sharedPreferences2;
        boolean z7;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar6;
        ?? r13;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar7;
        ?? r14;
        boolean zD;
        ?? r0;
        String string6;
        boolean z8;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar8;
        JSONObject jSONObject8;
        JSONObject jSONObject9;
        JSONObject jSONObject10;
        JSONObject jSONObject11;
        ?? sharedPreferences3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar9;
        boolean z9;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        JSONObject jSONObjectOptJSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar10;
        JSONObject jSONObject12;
        JSONObject jSONObjectOptJSONObject3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11;
        String str17;
        String str18;
        String str19;
        String str20;
        JSONObject jSONObjectE2;
        SharedPreferences sharedPreferencesB;
        C0166p c0166p;
        JSONObject jSONObject13;
        String str21;
        JSONObject jSONObject14;
        C0166p c0166p2;
        String string7;
        JSONObject jSONObject15;
        String string8;
        String string9;
        JSONObject jSONObject16;
        String string10;
        String string11;
        JSONObject jSONObject17;
        String strOptString2;
        boolean z10;
        SharedPreferences sharedPreferences4;
        JSONObject jSONObject18;
        String string12;
        JSONObject jSONObject19;
        String string13;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z11;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        Date dateB;
        Date dateB2;
        String str22 = "DomainData";
        String str23 = "MobileData";
        String str24 = "OTData";
        str24 = "OTCMP";
        String str25 = "OT_ACTIVE_PROFILE_ID";
        String str26 = "com.onetrust.otpublishers.headless.preference";
        String str27 = "";
        String str28 = "AppDataParser";
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (z) {
                                        Context context4 = this.a;
                                        SharedPreferences sharedPreferences5 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                        boolean z12 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z12) {
                                            if (C0158h.a(Boolean.FALSE, (z12 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string14 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                                str2 = "activeprofileId = ";
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string14);
                                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences5, string14);
                                                z11 = true;
                                            }
                                            hVar2 = null;
                                            if (!com.onetrust.otpublishers.headless.cmp.g.a && z11) {
                                                sharedPreferences5 = aVar2;
                                            } else if (z11) {
                                                sharedPreferences5 = hVar2;
                                            }
                                            if (sharedPreferences5.contains("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS") && sharedPreferences5.contains("OT_IAB_TCStr_Created")) {
                                                String string15 = sharedPreferences5.getString("OT_IAB_TCStr_Created", "");
                                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string15) && (dateB2 = com.onetrust.otpublishers.headless.Internal.d.b(string15)) != null) {
                                                    sharedPreferences5.edit().putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", dateB2.getTime()).apply();
                                                    OTLogger.a("TCStringDate", 2, "Updating tc string created date in milliseconds,Date = " + string15 + " , milliseconds = " + dateB2.getTime());
                                                }
                                            }
                                            if (sharedPreferences5.contains("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS") && sharedPreferences5.contains("OT_IAB_TCStr_LastUpdated")) {
                                                String string16 = sharedPreferences5.getString("OT_IAB_TCStr_LastUpdated", "");
                                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string16) && (dateB = com.onetrust.otpublishers.headless.Internal.d.b(string16)) != null) {
                                                    sharedPreferences5.edit().putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", dateB.getTime()).apply();
                                                    c = 2;
                                                    OTLogger.a("TCStringDate", 2, "Updating tc string updated date in milliseconds,Date = " + string16 + " , milliseconds = " + dateB.getTime());
                                                }
                                            }
                                            eVar = this.b;
                                            sharedPreferencesB = eVar.b();
                                            eVar2 = eVar;
                                            c0166p = new C0166p(this.b);
                                            if (str != null) {
                                                jSONObject13 = new JSONObject(str);
                                                if (jSONObject13.has("culture")) {
                                                    try {
                                                        C0166p.a("parsing and saving OTT data", "");
                                                        jSONObject14 = jSONObject13.getJSONObject("culture");
                                                        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
                                                        c0166p2 = c0166p;
                                                        str21 = "OT_ACTIVE_PROFILE_ID";
                                                        try {
                                                            if (jSONObject14 instanceof JSONObject) {
                                                                string7 = JSONObjectInstrumentation.toString(jSONObject14);
                                                            } else {
                                                                string7 = jSONObject14.toString();
                                                            }
                                                            editorEdit.putString("OT_CULTURE_DATA", string7).apply();
                                                            C0166p.a(sharedPreferencesB, jSONObject14, this.d);
                                                            if (jSONObject14.has("CommonData")) {
                                                                jSONObject16 = jSONObject14.getJSONObject("CommonData");
                                                                SharedPreferences.Editor editorEdit2 = sharedPreferencesB.edit();
                                                                if (jSONObject16 instanceof JSONObject) {
                                                                    string10 = JSONObjectInstrumentation.toString(jSONObject16);
                                                                } else {
                                                                    string10 = jSONObject16.toString();
                                                                }
                                                                editorEdit2.putString("OTT_CULTURE_COMMON_DATA", string10).apply();
                                                                if (jSONObject16 instanceof JSONObject) {
                                                                    string11 = JSONObjectInstrumentation.toString(jSONObject16);
                                                                } else {
                                                                    string11 = jSONObject16.toString();
                                                                }
                                                                C0166p.a("common data : ", string11);
                                                            }
                                                            if (jSONObject14.has("MobileData")) {
                                                                jSONObject15 = jSONObject14.getJSONObject("MobileData");
                                                                SharedPreferences.Editor editorEdit3 = sharedPreferencesB.edit();
                                                                if (jSONObject15 instanceof JSONObject) {
                                                                    string8 = JSONObjectInstrumentation.toString(jSONObject15);
                                                                } else {
                                                                    string8 = jSONObject15.toString();
                                                                }
                                                                editorEdit3.putString("OT_MOBILE_DATA", string8).apply();
                                                                if (jSONObject15 instanceof JSONObject) {
                                                                    string9 = JSONObjectInstrumentation.toString(jSONObject15);
                                                                } else {
                                                                    string9 = jSONObject15.toString();
                                                                }
                                                                C0166p.a("mobile data json : ", string9);
                                                            }
                                                        } catch (Exception e) {
                                                            e = e;
                                                            z = z;
                                                            eVar2 = eVar2;
                                                            str25 = str21;
                                                            str3 = "OT_ENABLE_MULTI_PROFILE";
                                                            str4 = "culture";
                                                            i = 6;
                                                            C0160j.a(e, new StringBuilder("error while parsing ott data "), i, str24);
                                                            jSONObject = new JSONObject();
                                                            jSONObjectE2 = this.c.e();
                                                            JSONObject jSONObjectC = this.c.c();
                                                            b("AlertNoticeText", jSONObject, jSONObjectE2);
                                                            b("AlertCloseText", jSONObject, jSONObjectE2);
                                                            b("AlertMoreInfoText", jSONObject, jSONObjectE2);
                                                            b("CookieSettingButtonText", jSONObject, jSONObjectE2);
                                                            b("AlertAllowCookiesText", jSONObject, jSONObjectE2);
                                                            b("BannerTitle", jSONObject, jSONObjectE2);
                                                            a("ForceConsent", jSONObject, jSONObjectE2);
                                                            b("BannerPosition", jSONObject, jSONObjectE2);
                                                            b("BannerCloseButtonText", jSONObject, jSONObjectE2);
                                                            a("showBannerCloseButton", jSONObject, jSONObjectE2);
                                                            b("AlertLayout", jSONObject, jSONObjectE2);
                                                            a("Flat", jSONObject, jSONObjectE2);
                                                            a("FloatingFlat", jSONObject, jSONObjectE2);
                                                            a("FloatingRoundedCorner", jSONObject, jSONObjectE2);
                                                            a("FloatingRoundedIcon", jSONObject, jSONObjectE2);
                                                            a("FloatingRounded", jSONObject, jSONObjectE2);
                                                            a("CenterRounded", jSONObject, jSONObjectE2);
                                                            b("BannerIABPartnersLink", jSONObject, jSONObjectE2);
                                                            b("BannerPurposeTitle", jSONObject, jSONObjectE2);
                                                            b("BannerPurposeDescription", jSONObject, jSONObjectE2);
                                                            b("BannerFeatureTitle", jSONObject, jSONObjectE2);
                                                            b("BannerFeatureDescription", jSONObject, jSONObjectE2);
                                                            b("BannerLink", jSONObject, jSONObjectE2);
                                                            b("BannerLinkText", jSONObject, jSONObjectE2);
                                                            a("BannerShowRejectAllButton", jSONObject, jSONObjectE2);
                                                            b("BannerRejectAllButtonText", jSONObject, jSONObjectE2);
                                                            a("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectE2);
                                                            b("BannerCustomCSS", jSONObject, jSONObjectC);
                                                            b("BannerMPButtonColor", jSONObject, jSONObjectC);
                                                            b("BannerMPButtonTextColor", jSONObject, jSONObjectC);
                                                            b("TextColor", jSONObject, jSONObjectC);
                                                            b("ButtonColor", jSONObject, jSONObjectC);
                                                            b("ButtonTextColor", jSONObject, jSONObjectC);
                                                            b("BackgroundColor", jSONObject, jSONObjectC);
                                                            b("OptanonLogo", jSONObject, jSONObjectC);
                                                            b("BannerLinksTextColor", jSONObject, jSONObjectC);
                                                            a("ShowBannerAcceptButton", jSONObject, jSONObjectC);
                                                            a("ShowBannerCookieSettings", jSONObject, jSONObjectC);
                                                            a(jSONObject, jSONObjectE2);
                                                            b("BannerAdditionalDescription", jSONObject, jSONObjectE2);
                                                            b("BannerAdditionalDescPlacement", jSONObject, jSONObjectE2);
                                                            if (jSONObjectE2.has("ReconsentFrequencyDays")) {
                                                                jSONObject.put("ReconsentFrequencyDays", jSONObjectE2.getInt("ReconsentFrequencyDays"));
                                                            }
                                                            if (jSONObjectE2.has("IABReconsentFrequencyDays")) {
                                                                try {
                                                                    jSONObject.put("IABReconsentFrequencyDays", jSONObjectE2.getInt("IABReconsentFrequencyDays"));
                                                                } catch (JSONException e2) {
                                                                    OTLogger.a(str24, i, "Error in appending pc int data key. key = IABReconsentFrequencyDaysError message : " + e2.getMessage());
                                                                }
                                                            }
                                                            b("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectE2);
                                                            b("BannerCloseButtonText", jSONObject, jSONObjectE2);
                                                            b("BannerLogoAriaLabel", jSONObject, jSONObjectE2);
                                                            if (jSONObject instanceof JSONObject) {
                                                                string = JSONObjectInstrumentation.toString(jSONObject);
                                                            } else {
                                                                string = jSONObject.toString();
                                                            }
                                                            this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
                                                            aVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b();
                                                            aVarB.getClass();
                                                            String str29 = "OneTrust";
                                                            if (string != null) {
                                                                try {
                                                                    if (!string.isEmpty()) {
                                                                        aVarB.a = new JSONObject(string);
                                                                    }
                                                                } catch (JSONException e3) {
                                                                    C0159i.a(e3, new StringBuilder("Banner Data not found on TV, err = "), i, "OneTrust");
                                                                }
                                                            }
                                                            context = this.a;
                                                            jSONObject9 = new JSONObject(str);
                                                            if (jSONObject9.has(str4)) {
                                                                jSONObject10 = jSONObject9.getJSONObject(str4);
                                                                if (jSONObject10.has("MobileData")) {
                                                                    jSONObject11 = jSONObject10.getJSONObject("MobileData");
                                                                    I.a(context, jSONObject11);
                                                                    str26 = str26;
                                                                    try {
                                                                        str6 = null;
                                                                        sharedPreferences3 = context.getSharedPreferences(str26.concat("OTT_DEFAULT_USER"), 0);
                                                                        r9 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                        try {
                                                                            if (r9 != 0) {
                                                                                if (r9 != 0) {
                                                                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                                                } else {
                                                                                    try {
                                                                                        eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                                                    } catch (JSONException e4) {
                                                                                        e = e4;
                                                                                        str23 = str3;
                                                                                        str2 = str2;
                                                                                        str6 = str25;
                                                                                        str27 = "OneTrust";
                                                                                        r9 = str27;
                                                                                        str5 = str28;
                                                                                        C0159i.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str5);
                                                                                        r10 = r9;
                                                                                        str7 = str27;
                                                                                        jSONObjectE = this.c.e();
                                                                                        jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                                                                                        if (jSONObjectOptJSONObject != null) {
                                                                                            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                                        }
                                                                                        jSONObject8 = new JSONObject(str);
                                                                                        str8 = "domain";
                                                                                        if (jSONObject8.has(str8)) {
                                                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                                                            try {
                                                                                                String strOptString3 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                                                                                C0167q c0167q = this.i;
                                                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar12 = this.b;
                                                                                                c0167q.getClass();
                                                                                                C0167q.a(eVar12, strOptString3);
                                                                                                this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                                                                                            } catch (JSONException e5) {
                                                                                                e = e5;
                                                                                                zA = false;
                                                                                                z2 = zA;
                                                                                                str9 = str24;
                                                                                                C0159i.a(e, new StringBuilder("error in formatting ott data with err = "), 6, str9);
                                                                                                strB = b();
                                                                                                cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                                                                                cVarB.getClass();
                                                                                                if (strB != null) {
                                                                                                    try {
                                                                                                        if (!strB.isEmpty()) {
                                                                                                            cVarB.a = new JSONObject(strB);
                                                                                                        }
                                                                                                    } catch (JSONException e6) {
                                                                                                        String str30 = str7;
                                                                                                        C0159i.a(e6, new StringBuilder("PC Data not found, err = "), 6, str30);
                                                                                                        str10 = str30;
                                                                                                    }
                                                                                                }
                                                                                                str10 = str7;
                                                                                                C0153c.a(this.b, "OTT_PC_DATA", strB);
                                                                                                if (z2) {
                                                                                                    try {
                                                                                                        string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                                        cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                                                                                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                                        if (proxyDomainURLString.isEmpty()) {
                                                                                                            r20 = r10;
                                                                                                            oTResponse2 = oTResponse;
                                                                                                            c0162l = oTCallback;
                                                                                                        } else {
                                                                                                            r20 = r10;
                                                                                                            oTResponse2 = oTResponse;
                                                                                                            try {
                                                                                                                c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                                                                                string2 = proxyDomainURLString;
                                                                                                                r20 = r20;
                                                                                                            } catch (MalformedURLException | JSONException e7) {
                                                                                                                e = e7;
                                                                                                                C0160j.a(e, new StringBuilder("Error on getting globalVendorListUrl : "), 6, str9);
                                                                                                                r21 = r20;
                                                                                                            }
                                                                                                        }
                                                                                                        cVar.a(string2, c0162l, oTResponse2);
                                                                                                        r21 = r20;
                                                                                                    } catch (MalformedURLException | JSONException e8) {
                                                                                                        e = e8;
                                                                                                        r20 = r10;
                                                                                                    }
                                                                                                } else {
                                                                                                    r21 = r10;
                                                                                                }
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                                                                                    r5 = r21;
                                                                                                } else {
                                                                                                    try {
                                                                                                        jSONObject3 = new JSONObject(str);
                                                                                                        if (jSONObject3.has(str4)) {
                                                                                                            jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                                            if (jSONObject4.has("OTTData")) {
                                                                                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                                if (jSONObject5 instanceof JSONObject) {
                                                                                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                                } else {
                                                                                                                    string3 = jSONObject5.toString();
                                                                                                                }
                                                                                                                r5 = string3;
                                                                                                            } else {
                                                                                                                r5 = 0;
                                                                                                            }
                                                                                                        } else {
                                                                                                            r5 = r21;
                                                                                                        }
                                                                                                    } catch (JSONException e9) {
                                                                                                        C0159i.a(e9, new StringBuilder("error while parsing OTT data, err : "), 6, str5);
                                                                                                    }
                                                                                                }
                                                                                                bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                                                                                bVarB.getClass();
                                                                                                if (r5 != 0) {
                                                                                                    try {
                                                                                                        if (!r5.isEmpty()) {
                                                                                                            bVarB.a = new JSONObject((String) r5);
                                                                                                        }
                                                                                                    } catch (JSONException e10) {
                                                                                                        C0159i.a(e10, new StringBuilder("OTT Data not found on TV, err = "), 6, str10);
                                                                                                    }
                                                                                                }
                                                                                                C0153c.a(this.b, "OT_OTT_DATA", r5);
                                                                                                c(strB, this.c.d());
                                                                                                a(str);
                                                                                                if (this.c.c.b()) {
                                                                                                    OTLogger.a(str9, "setting vendors to object if empty");
                                                                                                    oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                                }
                                                                                                C0166p.a(this.c, jSONObjectE);
                                                                                                if (z) {
                                                                                                    context3 = this.a;
                                                                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                                    str13 = str26;
                                                                                                    sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                                                                                    z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                                    if (z7) {
                                                                                                        if (z7) {
                                                                                                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                                                                            ?? r15 = r21;
                                                                                                            str15 = str6;
                                                                                                            String string17 = sharedPreferences2.getString(str15, r15);
                                                                                                            eVar6 = eVar5;
                                                                                                            str12 = strB;
                                                                                                            str14 = str2;
                                                                                                            jSONObject6 = jSONObjectE;
                                                                                                            str11 = str9;
                                                                                                            str16 = str24;
                                                                                                            OTLogger.a(str16, 3, str14 + string17);
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string17);
                                                                                                            r14 = r15;
                                                                                                        } else {
                                                                                                            jSONObject6 = jSONObjectE;
                                                                                                            str11 = str9;
                                                                                                            eVar6 = eVar5;
                                                                                                            str12 = strB;
                                                                                                            r13 = r21;
                                                                                                            str14 = str2;
                                                                                                            str15 = str6;
                                                                                                            str16 = str24;
                                                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                            } else {
                                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                            }
                                                                                                            r14 = r13;
                                                                                                            if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                                r14 = r13;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        jSONObject6 = jSONObjectE;
                                                                                                        str11 = str9;
                                                                                                        eVar6 = eVar5;
                                                                                                        str12 = strB;
                                                                                                        r13 = r21;
                                                                                                        str14 = str2;
                                                                                                        str15 = str6;
                                                                                                        str16 = str24;
                                                                                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        r14 = r13;
                                                                                                        if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                            r14 = r13;
                                                                                                        }
                                                                                                    }
                                                                                                    PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                                    C0167q c0167q2 = this.i;
                                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar13 = this.b;
                                                                                                    c0167q2.getClass();
                                                                                                    String string18 = eVar13.b().getString("OT_TEMPLATE_TYPE", r14);
                                                                                                    zD = com.onetrust.otpublishers.headless.Internal.d.d(string18);
                                                                                                    r0 = string18;
                                                                                                    if (zD) {
                                                                                                        r0 = r14;
                                                                                                    }
                                                                                                    if (C0167q.a((String) r0)) {
                                                                                                        z3 = true;
                                                                                                        if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                                                                            string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                                                                                z8 = Boolean.parseBoolean(string6);
                                                                                                            }
                                                                                                        }
                                                                                                        b(str, z8);
                                                                                                        r11 = r14;
                                                                                                    } else {
                                                                                                        z3 = true;
                                                                                                    }
                                                                                                    z8 = false;
                                                                                                    b(str, z8);
                                                                                                    r11 = r14;
                                                                                                } else {
                                                                                                    str11 = str9;
                                                                                                    str12 = strB;
                                                                                                    str13 = str26;
                                                                                                    r11 = r21;
                                                                                                    str14 = str2;
                                                                                                    str15 = str6;
                                                                                                    str16 = str24;
                                                                                                    z3 = true;
                                                                                                    jSONObject6 = jSONObjectE;
                                                                                                }
                                                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar14 = this.b;
                                                                                                context2 = this.a;
                                                                                                sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                                z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                                if (z4) {
                                                                                                    if (z4) {
                                                                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                    } else {
                                                                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                    }
                                                                                                    if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                                                                        String string19 = sharedPreferences.getString(str15, r11);
                                                                                                        OTLogger.a(str16, 3, str14 + string19);
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string19);
                                                                                                        z5 = false;
                                                                                                    } else {
                                                                                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                            z5 = false;
                                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            z5 = false;
                                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                        z5 = false;
                                                                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                    } else {
                                                                                                        z5 = false;
                                                                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                    }
                                                                                                    if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                                    }
                                                                                                }
                                                                                                string4 = eVar14.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                                                                                    j = 0;
                                                                                                } else {
                                                                                                    j = Long.parseLong(string4);
                                                                                                }
                                                                                                if (j == 0) {
                                                                                                    z6 = z3;
                                                                                                } else {
                                                                                                    z6 = z5;
                                                                                                }
                                                                                                a(str, z6);
                                                                                                jSONObject7 = new JSONObject(str);
                                                                                                if (jSONObject7.has(str4)) {
                                                                                                    new K(this.a).a(jSONObject7);
                                                                                                }
                                                                                                JSONObject jSONObject20 = jSONObject6;
                                                                                                Q.a(this.c, jSONObject20);
                                                                                                SharedPreferences sharedPreferencesB2 = this.b.b();
                                                                                                boolean z13 = this.e;
                                                                                                JSONArray jSONArray = this.f;
                                                                                                JSONArray jSONArray2 = this.g;
                                                                                                this.i.getClass();
                                                                                                strOptString = jSONObject20.optString("IabType");
                                                                                                if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                                    z3 = z5;
                                                                                                }
                                                                                                C0167q.a(sharedPreferencesB2, z13, jSONArray, jSONArray2, z3);
                                                                                                C0167q c0167q3 = this.i;
                                                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar15 = this.b;
                                                                                                c0167q3.getClass();
                                                                                                string5 = eVar15.b().getString("OT_TEMPLATE_TYPE", r11);
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                                                                                    r12 = r11;
                                                                                                } else {
                                                                                                    r12 = string5;
                                                                                                }
                                                                                                u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                                                                                if (z) {
                                                                                                    c(this.c.i());
                                                                                                    c();
                                                                                                }
                                                                                                return z2;
                                                                                            }
                                                                                        } else {
                                                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                                                        }
                                                                                        if (jSONObject8.has(str4)) {
                                                                                            zA = a(jSONObject8, z);
                                                                                            try {
                                                                                                b(jSONObject8);
                                                                                                z2 = zA;
                                                                                                str9 = str24;
                                                                                            } catch (JSONException e11) {
                                                                                                e = e11;
                                                                                                z2 = zA;
                                                                                                str9 = str24;
                                                                                                C0159i.a(e, new StringBuilder("error in formatting ott data with err = "), 6, str9);
                                                                                            }
                                                                                        } else {
                                                                                            str9 = str24;
                                                                                            z2 = false;
                                                                                        }
                                                                                        strB = b();
                                                                                        cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                                                                        cVarB.getClass();
                                                                                        if (strB != null) {
                                                                                            if (!strB.isEmpty()) {
                                                                                                cVarB.a = new JSONObject(strB);
                                                                                            }
                                                                                        }
                                                                                        str10 = str7;
                                                                                        C0153c.a(this.b, "OTT_PC_DATA", strB);
                                                                                        if (z2) {
                                                                                            string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                            cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                                                                            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                            if (proxyDomainURLString.isEmpty()) {
                                                                                                r20 = r10;
                                                                                                oTResponse2 = oTResponse;
                                                                                                c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                                                                string2 = proxyDomainURLString;
                                                                                                r20 = r20;
                                                                                            } else {
                                                                                                r20 = r10;
                                                                                                oTResponse2 = oTResponse;
                                                                                                c0162l = oTCallback;
                                                                                            }
                                                                                            cVar.a(string2, c0162l, oTResponse2);
                                                                                            r21 = r20;
                                                                                        } else {
                                                                                            r21 = r10;
                                                                                        }
                                                                                        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                                                                            jSONObject3 = new JSONObject(str);
                                                                                            if (jSONObject3.has(str4)) {
                                                                                                jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                                if (jSONObject4.has("OTTData")) {
                                                                                                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                    if (jSONObject5 instanceof JSONObject) {
                                                                                                        string3 = jSONObject5.toString();
                                                                                                    } else {
                                                                                                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                    }
                                                                                                    r5 = string3;
                                                                                                } else {
                                                                                                    r5 = 0;
                                                                                                }
                                                                                            } else {
                                                                                                r5 = r21;
                                                                                            }
                                                                                        } else {
                                                                                            r5 = r21;
                                                                                        }
                                                                                        bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                                                                        bVarB.getClass();
                                                                                        if (r5 != 0) {
                                                                                            if (!r5.isEmpty()) {
                                                                                                bVarB.a = new JSONObject((String) r5);
                                                                                            }
                                                                                        }
                                                                                        C0153c.a(this.b, "OT_OTT_DATA", r5);
                                                                                        c(strB, this.c.d());
                                                                                        a(str);
                                                                                        if (this.c.c.b()) {
                                                                                            OTLogger.a(str9, "setting vendors to object if empty");
                                                                                            oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                        }
                                                                                        C0166p.a(this.c, jSONObjectE);
                                                                                        if (z) {
                                                                                            context3 = this.a;
                                                                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                            str13 = str26;
                                                                                            sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                                                                            z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                            if (z7) {
                                                                                                jSONObject6 = jSONObjectE;
                                                                                                str11 = str9;
                                                                                                eVar6 = eVar5;
                                                                                                str12 = strB;
                                                                                                r13 = r21;
                                                                                                str14 = str2;
                                                                                                str15 = str6;
                                                                                                str16 = str24;
                                                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                } else {
                                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                }
                                                                                                r14 = r13;
                                                                                                if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                    r14 = r13;
                                                                                                }
                                                                                            } else {
                                                                                                if (z7) {
                                                                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                } else {
                                                                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                }
                                                                                                if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                                                                    ?? r16 = r21;
                                                                                                    str15 = str6;
                                                                                                    String string110 = sharedPreferences2.getString(str15, r16);
                                                                                                    eVar6 = eVar5;
                                                                                                    str12 = strB;
                                                                                                    str14 = str2;
                                                                                                    jSONObject6 = jSONObjectE;
                                                                                                    str11 = str9;
                                                                                                    str16 = str24;
                                                                                                    OTLogger.a(str16, 3, str14 + string110);
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string110);
                                                                                                    r14 = r16;
                                                                                                } else {
                                                                                                    jSONObject6 = jSONObjectE;
                                                                                                    str11 = str9;
                                                                                                    eVar6 = eVar5;
                                                                                                    str12 = strB;
                                                                                                    r13 = r21;
                                                                                                    str14 = str2;
                                                                                                    str15 = str6;
                                                                                                    str16 = str24;
                                                                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                    } else {
                                                                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                    }
                                                                                                    r14 = r13;
                                                                                                    if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                        r14 = r13;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                            C0167q c0167q4 = this.i;
                                                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar16 = this.b;
                                                                                            c0167q4.getClass();
                                                                                            String string111 = eVar16.b().getString("OT_TEMPLATE_TYPE", r14);
                                                                                            zD = com.onetrust.otpublishers.headless.Internal.d.d(string111);
                                                                                            r0 = string111;
                                                                                            if (zD) {
                                                                                                r0 = r14;
                                                                                            }
                                                                                            if (C0167q.a((String) r0)) {
                                                                                                z3 = true;
                                                                                            } else {
                                                                                                z3 = true;
                                                                                                if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                                                                    string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                                                                        z8 = Boolean.parseBoolean(string6);
                                                                                                    }
                                                                                                }
                                                                                                b(str, z8);
                                                                                                r11 = r14;
                                                                                            }
                                                                                            z8 = false;
                                                                                            b(str, z8);
                                                                                            r11 = r14;
                                                                                        } else {
                                                                                            str11 = str9;
                                                                                            str12 = strB;
                                                                                            str13 = str26;
                                                                                            r11 = r21;
                                                                                            str14 = str2;
                                                                                            str15 = str6;
                                                                                            str16 = str24;
                                                                                            z3 = true;
                                                                                            jSONObject6 = jSONObjectE;
                                                                                        }
                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar17 = this.b;
                                                                                        context2 = this.a;
                                                                                        sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                        z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                        if (z4) {
                                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                z5 = false;
                                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                z5 = false;
                                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                            }
                                                                                        } else {
                                                                                            if (z4) {
                                                                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                                                                String string112 = sharedPreferences.getString(str15, r11);
                                                                                                OTLogger.a(str16, 3, str14 + string112);
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string112);
                                                                                                z5 = false;
                                                                                            } else {
                                                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                    z5 = false;
                                                                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                } else {
                                                                                                    z5 = false;
                                                                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                }
                                                                                                if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        string4 = eVar17.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                                                                        if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                                                                            j = 0;
                                                                                        } else {
                                                                                            j = Long.parseLong(string4);
                                                                                        }
                                                                                        if (j == 0) {
                                                                                            z6 = z3;
                                                                                        } else {
                                                                                            z6 = z5;
                                                                                        }
                                                                                        a(str, z6);
                                                                                        jSONObject7 = new JSONObject(str);
                                                                                        if (jSONObject7.has(str4)) {
                                                                                            new K(this.a).a(jSONObject7);
                                                                                        }
                                                                                        JSONObject jSONObject21 = jSONObject6;
                                                                                        Q.a(this.c, jSONObject21);
                                                                                        SharedPreferences sharedPreferencesB3 = this.b.b();
                                                                                        boolean z14 = this.e;
                                                                                        JSONArray jSONArray3 = this.f;
                                                                                        JSONArray jSONArray4 = this.g;
                                                                                        this.i.getClass();
                                                                                        strOptString = jSONObject21.optString("IabType");
                                                                                        if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                            z3 = z5;
                                                                                        }
                                                                                        C0167q.a(sharedPreferencesB3, z14, jSONArray3, jSONArray4, z3);
                                                                                        C0167q c0167q5 = this.i;
                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar18 = this.b;
                                                                                        c0167q5.getClass();
                                                                                        string5 = eVar18.b().getString("OT_TEMPLATE_TYPE", r11);
                                                                                        if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                                                                            r12 = r11;
                                                                                        } else {
                                                                                            r12 = string5;
                                                                                        }
                                                                                        u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                                                                        if (z) {
                                                                                            c(this.c.i());
                                                                                            c();
                                                                                        }
                                                                                        return z2;
                                                                                    }
                                                                                }
                                                                                str23 = str3;
                                                                                try {
                                                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar11.b().getString(str23, Boolean.FALSE.toString()))) {
                                                                                        str17 = str27;
                                                                                        str6 = str25;
                                                                                        try {
                                                                                            String string20 = sharedPreferences3.getString(str6, str17);
                                                                                            str26 = str26;
                                                                                            try {
                                                                                                str19 = "OneTrust";
                                                                                                str20 = str2;
                                                                                                try {
                                                                                                    str2 = str20;
                                                                                                    str24 = str24;
                                                                                                    str24 = str24;
                                                                                                    OTLogger.a(str24, 3, str20 + string20);
                                                                                                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string20);
                                                                                                    z9 = true;
                                                                                                    hVar = null;
                                                                                                    r9 = str17;
                                                                                                    str27 = str19;
                                                                                                } catch (JSONException e12) {
                                                                                                    e = e12;
                                                                                                    str2 = str20;
                                                                                                    str18 = str19;
                                                                                                    r9 = str17;
                                                                                                    str27 = str18;
                                                                                                    str5 = str28;
                                                                                                    C0159i.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str5);
                                                                                                    r10 = r9;
                                                                                                    str7 = str27;
                                                                                                    jSONObjectE = this.c.e();
                                                                                                    jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                                                                                                    if (jSONObjectOptJSONObject != null) {
                                                                                                        this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                                                    }
                                                                                                    jSONObject8 = new JSONObject(str);
                                                                                                    str8 = "domain";
                                                                                                    if (jSONObject8.has(str8)) {
                                                                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                                                                        String strOptString4 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                                                                                        C0167q c0167q6 = this.i;
                                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar19 = this.b;
                                                                                                        c0167q6.getClass();
                                                                                                        C0167q.a(eVar19, strOptString4);
                                                                                                        this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                                                                                                    } else {
                                                                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                                                                    }
                                                                                                    if (jSONObject8.has(str4)) {
                                                                                                        zA = a(jSONObject8, z);
                                                                                                        b(jSONObject8);
                                                                                                        z2 = zA;
                                                                                                        str9 = str24;
                                                                                                    } else {
                                                                                                        str9 = str24;
                                                                                                        z2 = false;
                                                                                                    }
                                                                                                    strB = b();
                                                                                                    cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                                                                                    cVarB.getClass();
                                                                                                    if (strB != null) {
                                                                                                        if (!strB.isEmpty()) {
                                                                                                            cVarB.a = new JSONObject(strB);
                                                                                                        }
                                                                                                    }
                                                                                                    str10 = str7;
                                                                                                    C0153c.a(this.b, "OTT_PC_DATA", strB);
                                                                                                    if (z2) {
                                                                                                        string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                                        cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                                                                                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                                        if (proxyDomainURLString.isEmpty()) {
                                                                                                            r20 = r10;
                                                                                                            oTResponse2 = oTResponse;
                                                                                                            c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                                                                            string2 = proxyDomainURLString;
                                                                                                            r20 = r20;
                                                                                                        } else {
                                                                                                            r20 = r10;
                                                                                                            oTResponse2 = oTResponse;
                                                                                                            c0162l = oTCallback;
                                                                                                        }
                                                                                                        cVar.a(string2, c0162l, oTResponse2);
                                                                                                        r21 = r20;
                                                                                                    } else {
                                                                                                        r21 = r10;
                                                                                                    }
                                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                                                                                        jSONObject3 = new JSONObject(str);
                                                                                                        if (jSONObject3.has(str4)) {
                                                                                                            jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                                            if (jSONObject4.has("OTTData")) {
                                                                                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                                if (jSONObject5 instanceof JSONObject) {
                                                                                                                    string3 = jSONObject5.toString();
                                                                                                                } else {
                                                                                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                                }
                                                                                                                r5 = string3;
                                                                                                            } else {
                                                                                                                r5 = 0;
                                                                                                            }
                                                                                                        } else {
                                                                                                            r5 = r21;
                                                                                                        }
                                                                                                    } else {
                                                                                                        r5 = r21;
                                                                                                    }
                                                                                                    bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                                                                                    bVarB.getClass();
                                                                                                    if (r5 != 0) {
                                                                                                        if (!r5.isEmpty()) {
                                                                                                            bVarB.a = new JSONObject((String) r5);
                                                                                                        }
                                                                                                    }
                                                                                                    C0153c.a(this.b, "OT_OTT_DATA", r5);
                                                                                                    c(strB, this.c.d());
                                                                                                    a(str);
                                                                                                    if (this.c.c.b()) {
                                                                                                        OTLogger.a(str9, "setting vendors to object if empty");
                                                                                                        oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                                    }
                                                                                                    C0166p.a(this.c, jSONObjectE);
                                                                                                    if (z) {
                                                                                                        context3 = this.a;
                                                                                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                                        str13 = str26;
                                                                                                        sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                                                                                        z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                                        if (z7) {
                                                                                                            jSONObject6 = jSONObjectE;
                                                                                                            str11 = str9;
                                                                                                            eVar6 = eVar5;
                                                                                                            str12 = strB;
                                                                                                            r13 = r21;
                                                                                                            str14 = str2;
                                                                                                            str15 = str6;
                                                                                                            str16 = str24;
                                                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                            } else {
                                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                            }
                                                                                                            r14 = r13;
                                                                                                            if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                                r14 = r13;
                                                                                                            }
                                                                                                        } else {
                                                                                                            if (z7) {
                                                                                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                            } else {
                                                                                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                            }
                                                                                                            if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                                                                                ?? r17 = r21;
                                                                                                                str15 = str6;
                                                                                                                String string113 = sharedPreferences2.getString(str15, r17);
                                                                                                                eVar6 = eVar5;
                                                                                                                str12 = strB;
                                                                                                                str14 = str2;
                                                                                                                jSONObject6 = jSONObjectE;
                                                                                                                str11 = str9;
                                                                                                                str16 = str24;
                                                                                                                OTLogger.a(str16, 3, str14 + string113);
                                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string113);
                                                                                                                r14 = r17;
                                                                                                            } else {
                                                                                                                jSONObject6 = jSONObjectE;
                                                                                                                str11 = str9;
                                                                                                                eVar6 = eVar5;
                                                                                                                str12 = strB;
                                                                                                                r13 = r21;
                                                                                                                str14 = str2;
                                                                                                                str15 = str6;
                                                                                                                str16 = str24;
                                                                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                                } else {
                                                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                                }
                                                                                                                r14 = r13;
                                                                                                                if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                                    r14 = r13;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                                        C0167q c0167q7 = this.i;
                                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar110 = this.b;
                                                                                                        c0167q7.getClass();
                                                                                                        String string114 = eVar110.b().getString("OT_TEMPLATE_TYPE", r14);
                                                                                                        zD = com.onetrust.otpublishers.headless.Internal.d.d(string114);
                                                                                                        r0 = string114;
                                                                                                        if (zD) {
                                                                                                            r0 = r14;
                                                                                                        }
                                                                                                        if (C0167q.a((String) r0)) {
                                                                                                            z3 = true;
                                                                                                        } else {
                                                                                                            z3 = true;
                                                                                                            if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                                                                                string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                                                                                    z8 = Boolean.parseBoolean(string6);
                                                                                                                }
                                                                                                            }
                                                                                                            b(str, z8);
                                                                                                            r11 = r14;
                                                                                                        }
                                                                                                        z8 = false;
                                                                                                        b(str, z8);
                                                                                                        r11 = r14;
                                                                                                    } else {
                                                                                                        str11 = str9;
                                                                                                        str12 = strB;
                                                                                                        str13 = str26;
                                                                                                        r11 = r21;
                                                                                                        str14 = str2;
                                                                                                        str15 = str6;
                                                                                                        str16 = str24;
                                                                                                        z3 = true;
                                                                                                        jSONObject6 = jSONObjectE;
                                                                                                    }
                                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111 = this.b;
                                                                                                    context2 = this.a;
                                                                                                    sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                                    z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                                    if (z4) {
                                                                                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                            z5 = false;
                                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            z5 = false;
                                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (z4) {
                                                                                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                                                                            String string115 = sharedPreferences.getString(str15, r11);
                                                                                                            OTLogger.a(str16, 3, str14 + string115);
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string115);
                                                                                                            z5 = false;
                                                                                                        } else {
                                                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                                z5 = false;
                                                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                            } else {
                                                                                                                z5 = false;
                                                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                            }
                                                                                                            if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    string4 = eVar111.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                                                                                        j = 0;
                                                                                                    } else {
                                                                                                        j = Long.parseLong(string4);
                                                                                                    }
                                                                                                    if (j == 0) {
                                                                                                        z6 = z3;
                                                                                                    } else {
                                                                                                        z6 = z5;
                                                                                                    }
                                                                                                    a(str, z6);
                                                                                                    jSONObject7 = new JSONObject(str);
                                                                                                    if (jSONObject7.has(str4)) {
                                                                                                        new K(this.a).a(jSONObject7);
                                                                                                    }
                                                                                                    JSONObject jSONObject22 = jSONObject6;
                                                                                                    Q.a(this.c, jSONObject22);
                                                                                                    SharedPreferences sharedPreferencesB4 = this.b.b();
                                                                                                    boolean z15 = this.e;
                                                                                                    JSONArray jSONArray5 = this.f;
                                                                                                    JSONArray jSONArray6 = this.g;
                                                                                                    this.i.getClass();
                                                                                                    strOptString = jSONObject22.optString("IabType");
                                                                                                    if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                                        z3 = z5;
                                                                                                    }
                                                                                                    C0167q.a(sharedPreferencesB4, z15, jSONArray5, jSONArray6, z3);
                                                                                                    C0167q c0167q8 = this.i;
                                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar112 = this.b;
                                                                                                    c0167q8.getClass();
                                                                                                    string5 = eVar112.b().getString("OT_TEMPLATE_TYPE", r11);
                                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                                                                                        r12 = r11;
                                                                                                    } else {
                                                                                                        r12 = string5;
                                                                                                    }
                                                                                                    u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                                                                                    if (z) {
                                                                                                        c(this.c.i());
                                                                                                        c();
                                                                                                    }
                                                                                                    return z2;
                                                                                                }
                                                                                            } catch (JSONException e13) {
                                                                                                e = e13;
                                                                                                str2 = str2;
                                                                                                str18 = str29;
                                                                                                r9 = str17;
                                                                                                str27 = str18;
                                                                                                str5 = str28;
                                                                                                C0159i.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str5);
                                                                                                r10 = r9;
                                                                                                str7 = str27;
                                                                                                jSONObjectE = this.c.e();
                                                                                                jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                                                                                                if (jSONObjectOptJSONObject != null) {
                                                                                                    this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                                                }
                                                                                                jSONObject8 = new JSONObject(str);
                                                                                                str8 = "domain";
                                                                                                if (jSONObject8.has(str8)) {
                                                                                                    jSONObject2 = jSONObjectOptJSONObject;
                                                                                                    String strOptString5 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                                                                                    C0167q c0167q9 = this.i;
                                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar113 = this.b;
                                                                                                    c0167q9.getClass();
                                                                                                    C0167q.a(eVar113, strOptString5);
                                                                                                    this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                                                                                                } else {
                                                                                                    jSONObject2 = jSONObjectOptJSONObject;
                                                                                                }
                                                                                                if (jSONObject8.has(str4)) {
                                                                                                    zA = a(jSONObject8, z);
                                                                                                    b(jSONObject8);
                                                                                                    z2 = zA;
                                                                                                    str9 = str24;
                                                                                                } else {
                                                                                                    str9 = str24;
                                                                                                    z2 = false;
                                                                                                }
                                                                                                strB = b();
                                                                                                cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                                                                                cVarB.getClass();
                                                                                                if (strB != null) {
                                                                                                    if (!strB.isEmpty()) {
                                                                                                        cVarB.a = new JSONObject(strB);
                                                                                                    }
                                                                                                }
                                                                                                str10 = str7;
                                                                                                C0153c.a(this.b, "OTT_PC_DATA", strB);
                                                                                                if (z2) {
                                                                                                    string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                                    cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                                                                                    proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                                    if (proxyDomainURLString.isEmpty()) {
                                                                                                        r20 = r10;
                                                                                                        oTResponse2 = oTResponse;
                                                                                                        c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                                                                        string2 = proxyDomainURLString;
                                                                                                        r20 = r20;
                                                                                                    } else {
                                                                                                        r20 = r10;
                                                                                                        oTResponse2 = oTResponse;
                                                                                                        c0162l = oTCallback;
                                                                                                    }
                                                                                                    cVar.a(string2, c0162l, oTResponse2);
                                                                                                    r21 = r20;
                                                                                                } else {
                                                                                                    r21 = r10;
                                                                                                }
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                                                                                    jSONObject3 = new JSONObject(str);
                                                                                                    if (jSONObject3.has(str4)) {
                                                                                                        jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                                        if (jSONObject4.has("OTTData")) {
                                                                                                            jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                            if (jSONObject5 instanceof JSONObject) {
                                                                                                                string3 = jSONObject5.toString();
                                                                                                            } else {
                                                                                                                string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                            }
                                                                                                            r5 = string3;
                                                                                                        } else {
                                                                                                            r5 = 0;
                                                                                                        }
                                                                                                    } else {
                                                                                                        r5 = r21;
                                                                                                    }
                                                                                                } else {
                                                                                                    r5 = r21;
                                                                                                }
                                                                                                bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                                                                                bVarB.getClass();
                                                                                                if (r5 != 0) {
                                                                                                    if (!r5.isEmpty()) {
                                                                                                        bVarB.a = new JSONObject((String) r5);
                                                                                                    }
                                                                                                }
                                                                                                C0153c.a(this.b, "OT_OTT_DATA", r5);
                                                                                                c(strB, this.c.d());
                                                                                                a(str);
                                                                                                if (this.c.c.b()) {
                                                                                                    OTLogger.a(str9, "setting vendors to object if empty");
                                                                                                    oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                                }
                                                                                                C0166p.a(this.c, jSONObjectE);
                                                                                                if (z) {
                                                                                                    context3 = this.a;
                                                                                                    eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                                    str13 = str26;
                                                                                                    sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                                                                                    z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                                    if (z7) {
                                                                                                        jSONObject6 = jSONObjectE;
                                                                                                        str11 = str9;
                                                                                                        eVar6 = eVar5;
                                                                                                        str12 = strB;
                                                                                                        r13 = r21;
                                                                                                        str14 = str2;
                                                                                                        str15 = str6;
                                                                                                        str16 = str24;
                                                                                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        r14 = r13;
                                                                                                        if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                            r14 = r13;
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (z7) {
                                                                                                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                                                                            ?? r18 = r21;
                                                                                                            str15 = str6;
                                                                                                            String string116 = sharedPreferences2.getString(str15, r18);
                                                                                                            eVar6 = eVar5;
                                                                                                            str12 = strB;
                                                                                                            str14 = str2;
                                                                                                            jSONObject6 = jSONObjectE;
                                                                                                            str11 = str9;
                                                                                                            str16 = str24;
                                                                                                            OTLogger.a(str16, 3, str14 + string116);
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string116);
                                                                                                            r14 = r18;
                                                                                                        } else {
                                                                                                            jSONObject6 = jSONObjectE;
                                                                                                            str11 = str9;
                                                                                                            eVar6 = eVar5;
                                                                                                            str12 = strB;
                                                                                                            r13 = r21;
                                                                                                            str14 = str2;
                                                                                                            str15 = str6;
                                                                                                            str16 = str24;
                                                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                            } else {
                                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                            }
                                                                                                            r14 = r13;
                                                                                                            if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                                r14 = r13;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                                    C0167q c0167q10 = this.i;
                                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar114 = this.b;
                                                                                                    c0167q10.getClass();
                                                                                                    String string117 = eVar114.b().getString("OT_TEMPLATE_TYPE", r14);
                                                                                                    zD = com.onetrust.otpublishers.headless.Internal.d.d(string117);
                                                                                                    r0 = string117;
                                                                                                    if (zD) {
                                                                                                        r0 = r14;
                                                                                                    }
                                                                                                    if (C0167q.a((String) r0)) {
                                                                                                        z3 = true;
                                                                                                    } else {
                                                                                                        z3 = true;
                                                                                                        if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                                                                            string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                            if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                                                                                z8 = Boolean.parseBoolean(string6);
                                                                                                            }
                                                                                                        }
                                                                                                        b(str, z8);
                                                                                                        r11 = r14;
                                                                                                    }
                                                                                                    z8 = false;
                                                                                                    b(str, z8);
                                                                                                    r11 = r14;
                                                                                                } else {
                                                                                                    str11 = str9;
                                                                                                    str12 = strB;
                                                                                                    str13 = str26;
                                                                                                    r11 = r21;
                                                                                                    str14 = str2;
                                                                                                    str15 = str6;
                                                                                                    str16 = str24;
                                                                                                    z3 = true;
                                                                                                    jSONObject6 = jSONObjectE;
                                                                                                }
                                                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar115 = this.b;
                                                                                                context2 = this.a;
                                                                                                sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                                z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                                if (z4) {
                                                                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                        z5 = false;
                                                                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                    } else {
                                                                                                        z5 = false;
                                                                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                    }
                                                                                                    if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                                    }
                                                                                                } else {
                                                                                                    if (z4) {
                                                                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                    } else {
                                                                                                        eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                    }
                                                                                                    if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                                                                        String string118 = sharedPreferences.getString(str15, r11);
                                                                                                        OTLogger.a(str16, 3, str14 + string118);
                                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string118);
                                                                                                        z5 = false;
                                                                                                    } else {
                                                                                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                            z5 = false;
                                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                        } else {
                                                                                                            z5 = false;
                                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                                        }
                                                                                                        if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                string4 = eVar115.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                                                                                    j = 0;
                                                                                                } else {
                                                                                                    j = Long.parseLong(string4);
                                                                                                }
                                                                                                if (j == 0) {
                                                                                                    z6 = z3;
                                                                                                } else {
                                                                                                    z6 = z5;
                                                                                                }
                                                                                                a(str, z6);
                                                                                                jSONObject7 = new JSONObject(str);
                                                                                                if (jSONObject7.has(str4)) {
                                                                                                    new K(this.a).a(jSONObject7);
                                                                                                }
                                                                                                JSONObject jSONObject23 = jSONObject6;
                                                                                                Q.a(this.c, jSONObject23);
                                                                                                SharedPreferences sharedPreferencesB5 = this.b.b();
                                                                                                boolean z16 = this.e;
                                                                                                JSONArray jSONArray7 = this.f;
                                                                                                JSONArray jSONArray8 = this.g;
                                                                                                this.i.getClass();
                                                                                                strOptString = jSONObject23.optString("IabType");
                                                                                                if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                                    z3 = z5;
                                                                                                }
                                                                                                C0167q.a(sharedPreferencesB5, z16, jSONArray7, jSONArray8, z3);
                                                                                                C0167q c0167q11 = this.i;
                                                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar116 = this.b;
                                                                                                c0167q11.getClass();
                                                                                                string5 = eVar116.b().getString("OT_TEMPLATE_TYPE", r11);
                                                                                                if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                                                                                    r12 = r11;
                                                                                                } else {
                                                                                                    r12 = string5;
                                                                                                }
                                                                                                u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                                                                                if (z) {
                                                                                                    c(this.c.i());
                                                                                                    c();
                                                                                                }
                                                                                                return z2;
                                                                                            }
                                                                                        } catch (JSONException e14) {
                                                                                            e = e14;
                                                                                            str26 = str26;
                                                                                        }
                                                                                    }
                                                                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                                                                    jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                                                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                                                            boolean zOptBoolean = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                if (z9) {
                                                                                                    sharedPreferences3 = hVar;
                                                                                                }
                                                                                            } else if (z9) {
                                                                                                sharedPreferences3 = hVar;
                                                                                            }
                                                                                            sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean).apply();
                                                                                        }
                                                                                    }
                                                                                    if (jSONObject11.has("CustomJSON")) {
                                                                                        jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                                                        if (jSONObject12.has("OverrideTheme")) {
                                                                                            String string21 = jSONObject12.getString("OverrideTheme");
                                                                                            str5 = str28;
                                                                                            try {
                                                                                                OTLogger.a(str5, 4, "Mobile data, override theme = " + string21);
                                                                                                eVar10 = eVar2;
                                                                                                com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string21);
                                                                                            } catch (JSONException e15) {
                                                                                                e = e15;
                                                                                                C0159i.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str5);
                                                                                                r10 = r9;
                                                                                                str7 = str27;
                                                                                            }
                                                                                        } else {
                                                                                            eVar10 = eVar2;
                                                                                            str5 = str28;
                                                                                        }
                                                                                        if (z) {
                                                                                            try {
                                                                                                JSONObject jSONObject24 = jSONObject11.getJSONObject("ucPurposesData");
                                                                                                O ucpHandler = oTPublishersHeadlessSDK.getUcpHandler();
                                                                                                ucpHandler.a(jSONObject24);
                                                                                                ucpHandler.a();
                                                                                            } catch (JSONException e16) {
                                                                                                OTLogger.a(str5, 6, "Error in parseUCPData :" + e16.getMessage());
                                                                                            }
                                                                                        }
                                                                                        new J(eVar10).a(jSONObject11);
                                                                                        r10 = r9;
                                                                                        str7 = str27;
                                                                                    } else {
                                                                                        eVar10 = eVar2;
                                                                                        str5 = str28;
                                                                                        if (z) {
                                                                                            JSONObject jSONObject25 = jSONObject11.getJSONObject("ucPurposesData");
                                                                                            O ucpHandler2 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                                            ucpHandler2.a(jSONObject25);
                                                                                            ucpHandler2.a();
                                                                                        }
                                                                                        new J(eVar10).a(jSONObject11);
                                                                                        r10 = r9;
                                                                                        str7 = str27;
                                                                                    }
                                                                                } catch (JSONException e17) {
                                                                                    e = e17;
                                                                                    str2 = str2;
                                                                                    str6 = str25;
                                                                                    str27 = "OneTrust";
                                                                                    r9 = str27;
                                                                                    str5 = str28;
                                                                                    C0159i.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str5);
                                                                                    r10 = r9;
                                                                                    str7 = str27;
                                                                                    jSONObjectE = this.c.e();
                                                                                    jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                                                                                    if (jSONObjectOptJSONObject != null) {
                                                                                        this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                                    }
                                                                                    jSONObject8 = new JSONObject(str);
                                                                                    str8 = "domain";
                                                                                    if (jSONObject8.has(str8)) {
                                                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                                                        String strOptString6 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                                                                        C0167q c0167q12 = this.i;
                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar117 = this.b;
                                                                                        c0167q12.getClass();
                                                                                        C0167q.a(eVar117, strOptString6);
                                                                                        this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                                                                                    } else {
                                                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                                                    }
                                                                                    if (jSONObject8.has(str4)) {
                                                                                        zA = a(jSONObject8, z);
                                                                                        b(jSONObject8);
                                                                                        z2 = zA;
                                                                                        str9 = str24;
                                                                                    } else {
                                                                                        str9 = str24;
                                                                                        z2 = false;
                                                                                    }
                                                                                    strB = b();
                                                                                    cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                                                                    cVarB.getClass();
                                                                                    if (strB != null) {
                                                                                        if (!strB.isEmpty()) {
                                                                                            cVarB.a = new JSONObject(strB);
                                                                                        }
                                                                                    }
                                                                                    str10 = str7;
                                                                                    C0153c.a(this.b, "OTT_PC_DATA", strB);
                                                                                    if (z2) {
                                                                                        string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                        cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                                                                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                        if (proxyDomainURLString.isEmpty()) {
                                                                                            r20 = r10;
                                                                                            oTResponse2 = oTResponse;
                                                                                            c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                                                            string2 = proxyDomainURLString;
                                                                                            r20 = r20;
                                                                                        } else {
                                                                                            r20 = r10;
                                                                                            oTResponse2 = oTResponse;
                                                                                            c0162l = oTCallback;
                                                                                        }
                                                                                        cVar.a(string2, c0162l, oTResponse2);
                                                                                        r21 = r20;
                                                                                    } else {
                                                                                        r21 = r10;
                                                                                    }
                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                                                                        jSONObject3 = new JSONObject(str);
                                                                                        if (jSONObject3.has(str4)) {
                                                                                            jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                            if (jSONObject4.has("OTTData")) {
                                                                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                if (jSONObject5 instanceof JSONObject) {
                                                                                                    string3 = jSONObject5.toString();
                                                                                                } else {
                                                                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                }
                                                                                                r5 = string3;
                                                                                            } else {
                                                                                                r5 = 0;
                                                                                            }
                                                                                        } else {
                                                                                            r5 = r21;
                                                                                        }
                                                                                    } else {
                                                                                        r5 = r21;
                                                                                    }
                                                                                    bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                                                                    bVarB.getClass();
                                                                                    if (r5 != 0) {
                                                                                        if (!r5.isEmpty()) {
                                                                                            bVarB.a = new JSONObject((String) r5);
                                                                                        }
                                                                                    }
                                                                                    C0153c.a(this.b, "OT_OTT_DATA", r5);
                                                                                    c(strB, this.c.d());
                                                                                    a(str);
                                                                                    if (this.c.c.b()) {
                                                                                        OTLogger.a(str9, "setting vendors to object if empty");
                                                                                        oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                    }
                                                                                    C0166p.a(this.c, jSONObjectE);
                                                                                    if (z) {
                                                                                        context3 = this.a;
                                                                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                        str13 = str26;
                                                                                        sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                                                                        z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                        if (z7) {
                                                                                            jSONObject6 = jSONObjectE;
                                                                                            str11 = str9;
                                                                                            eVar6 = eVar5;
                                                                                            str12 = strB;
                                                                                            r13 = r21;
                                                                                            str14 = str2;
                                                                                            str15 = str6;
                                                                                            str16 = str24;
                                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            r14 = r13;
                                                                                            if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                r14 = r13;
                                                                                            }
                                                                                        } else {
                                                                                            if (z7) {
                                                                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                                                                ?? r19 = r21;
                                                                                                str15 = str6;
                                                                                                String string119 = sharedPreferences2.getString(str15, r19);
                                                                                                eVar6 = eVar5;
                                                                                                str12 = strB;
                                                                                                str14 = str2;
                                                                                                jSONObject6 = jSONObjectE;
                                                                                                str11 = str9;
                                                                                                str16 = str24;
                                                                                                OTLogger.a(str16, 3, str14 + string119);
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string119);
                                                                                                r14 = r19;
                                                                                            } else {
                                                                                                jSONObject6 = jSONObjectE;
                                                                                                str11 = str9;
                                                                                                eVar6 = eVar5;
                                                                                                str12 = strB;
                                                                                                r13 = r21;
                                                                                                str14 = str2;
                                                                                                str15 = str6;
                                                                                                str16 = str24;
                                                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                } else {
                                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                }
                                                                                                r14 = r13;
                                                                                                if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                    r14 = r13;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                        C0167q c0167q13 = this.i;
                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar118 = this.b;
                                                                                        c0167q13.getClass();
                                                                                        String string1110 = eVar118.b().getString("OT_TEMPLATE_TYPE", r14);
                                                                                        zD = com.onetrust.otpublishers.headless.Internal.d.d(string1110);
                                                                                        r0 = string1110;
                                                                                        if (zD) {
                                                                                            r0 = r14;
                                                                                        }
                                                                                        if (C0167q.a((String) r0)) {
                                                                                            z3 = true;
                                                                                        } else {
                                                                                            z3 = true;
                                                                                            if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                                                                string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                                                                    z8 = Boolean.parseBoolean(string6);
                                                                                                }
                                                                                            }
                                                                                            b(str, z8);
                                                                                            r11 = r14;
                                                                                        }
                                                                                        z8 = false;
                                                                                        b(str, z8);
                                                                                        r11 = r14;
                                                                                    } else {
                                                                                        str11 = str9;
                                                                                        str12 = strB;
                                                                                        str13 = str26;
                                                                                        r11 = r21;
                                                                                        str14 = str2;
                                                                                        str15 = str6;
                                                                                        str16 = str24;
                                                                                        z3 = true;
                                                                                        jSONObject6 = jSONObjectE;
                                                                                    }
                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar119 = this.b;
                                                                                    context2 = this.a;
                                                                                    sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                    z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                    if (z4) {
                                                                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                            z5 = false;
                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                        } else {
                                                                                            z5 = false;
                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                        }
                                                                                        if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                        }
                                                                                    } else {
                                                                                        if (z4) {
                                                                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                        } else {
                                                                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                        }
                                                                                        if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                                                            String string1111 = sharedPreferences.getString(str15, r11);
                                                                                            OTLogger.a(str16, 3, str14 + string1111);
                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string1111);
                                                                                            z5 = false;
                                                                                        } else {
                                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                z5 = false;
                                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                z5 = false;
                                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    string4 = eVar119.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                                                                        j = 0;
                                                                                    } else {
                                                                                        j = Long.parseLong(string4);
                                                                                    }
                                                                                    if (j == 0) {
                                                                                        z6 = z3;
                                                                                    } else {
                                                                                        z6 = z5;
                                                                                    }
                                                                                    a(str, z6);
                                                                                    jSONObject7 = new JSONObject(str);
                                                                                    if (jSONObject7.has(str4)) {
                                                                                        new K(this.a).a(jSONObject7);
                                                                                    }
                                                                                    JSONObject jSONObject26 = jSONObject6;
                                                                                    Q.a(this.c, jSONObject26);
                                                                                    SharedPreferences sharedPreferencesB6 = this.b.b();
                                                                                    boolean z17 = this.e;
                                                                                    JSONArray jSONArray9 = this.f;
                                                                                    JSONArray jSONArray10 = this.g;
                                                                                    this.i.getClass();
                                                                                    strOptString = jSONObject26.optString("IabType");
                                                                                    if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                        z3 = z5;
                                                                                    }
                                                                                    C0167q.a(sharedPreferencesB6, z17, jSONArray9, jSONArray10, z3);
                                                                                    C0167q c0167q14 = this.i;
                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1110 = this.b;
                                                                                    c0167q14.getClass();
                                                                                    string5 = eVar1110.b().getString("OT_TEMPLATE_TYPE", r11);
                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                                                                        r12 = r11;
                                                                                    } else {
                                                                                        r12 = string5;
                                                                                    }
                                                                                    u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                                                                    if (z) {
                                                                                        c(this.c.i());
                                                                                        c();
                                                                                    }
                                                                                    return z2;
                                                                                }
                                                                            } else {
                                                                                str23 = str3;
                                                                            }
                                                                            str26 = str26;
                                                                            str24 = str24;
                                                                            r9 = str27;
                                                                            str2 = str2;
                                                                            str24 = str24;
                                                                            str6 = str25;
                                                                            str27 = "OneTrust";
                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                try {
                                                                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                                                } catch (JSONException e18) {
                                                                                    e = e18;
                                                                                    str5 = str28;
                                                                                    C0159i.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str5);
                                                                                    r10 = r9;
                                                                                    str7 = str27;
                                                                                    jSONObjectE = this.c.e();
                                                                                    jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                                                                                    if (jSONObjectOptJSONObject != null) {
                                                                                        this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                                    }
                                                                                    jSONObject8 = new JSONObject(str);
                                                                                    str8 = "domain";
                                                                                    if (jSONObject8.has(str8)) {
                                                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                                                        String strOptString7 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                                                                        C0167q c0167q15 = this.i;
                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1111 = this.b;
                                                                                        c0167q15.getClass();
                                                                                        C0167q.a(eVar1111, strOptString7);
                                                                                        this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                                                                                    } else {
                                                                                        jSONObject2 = jSONObjectOptJSONObject;
                                                                                    }
                                                                                    if (jSONObject8.has(str4)) {
                                                                                        zA = a(jSONObject8, z);
                                                                                        b(jSONObject8);
                                                                                        z2 = zA;
                                                                                        str9 = str24;
                                                                                    } else {
                                                                                        str9 = str24;
                                                                                        z2 = false;
                                                                                    }
                                                                                    strB = b();
                                                                                    cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                                                                    cVarB.getClass();
                                                                                    if (strB != null) {
                                                                                        if (!strB.isEmpty()) {
                                                                                            cVarB.a = new JSONObject(strB);
                                                                                        }
                                                                                    }
                                                                                    str10 = str7;
                                                                                    C0153c.a(this.b, "OTT_PC_DATA", strB);
                                                                                    if (z2) {
                                                                                        string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                                        cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                                                                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                                        if (proxyDomainURLString.isEmpty()) {
                                                                                            r20 = r10;
                                                                                            oTResponse2 = oTResponse;
                                                                                            c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                                                            string2 = proxyDomainURLString;
                                                                                            r20 = r20;
                                                                                        } else {
                                                                                            r20 = r10;
                                                                                            oTResponse2 = oTResponse;
                                                                                            c0162l = oTCallback;
                                                                                        }
                                                                                        cVar.a(string2, c0162l, oTResponse2);
                                                                                        r21 = r20;
                                                                                    } else {
                                                                                        r21 = r10;
                                                                                    }
                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                                                                        jSONObject3 = new JSONObject(str);
                                                                                        if (jSONObject3.has(str4)) {
                                                                                            jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                            if (jSONObject4.has("OTTData")) {
                                                                                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                                if (jSONObject5 instanceof JSONObject) {
                                                                                                    string3 = jSONObject5.toString();
                                                                                                } else {
                                                                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                                }
                                                                                                r5 = string3;
                                                                                            } else {
                                                                                                r5 = 0;
                                                                                            }
                                                                                        } else {
                                                                                            r5 = r21;
                                                                                        }
                                                                                    } else {
                                                                                        r5 = r21;
                                                                                    }
                                                                                    bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                                                                    bVarB.getClass();
                                                                                    if (r5 != 0) {
                                                                                        if (!r5.isEmpty()) {
                                                                                            bVarB.a = new JSONObject((String) r5);
                                                                                        }
                                                                                    }
                                                                                    C0153c.a(this.b, "OT_OTT_DATA", r5);
                                                                                    c(strB, this.c.d());
                                                                                    a(str);
                                                                                    if (this.c.c.b()) {
                                                                                        OTLogger.a(str9, "setting vendors to object if empty");
                                                                                        oTPublishersHeadlessSDK.reInitVendorArray();
                                                                                    }
                                                                                    C0166p.a(this.c, jSONObjectE);
                                                                                    if (z) {
                                                                                        context3 = this.a;
                                                                                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                                        str13 = str26;
                                                                                        sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                                                                        z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                        if (z7) {
                                                                                            jSONObject6 = jSONObjectE;
                                                                                            str11 = str9;
                                                                                            eVar6 = eVar5;
                                                                                            str12 = strB;
                                                                                            r13 = r21;
                                                                                            str14 = str2;
                                                                                            str15 = str6;
                                                                                            str16 = str24;
                                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            r14 = r13;
                                                                                            if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                r14 = r13;
                                                                                            }
                                                                                        } else {
                                                                                            if (z7) {
                                                                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                                                                ?? r110 = r21;
                                                                                                str15 = str6;
                                                                                                String string1112 = sharedPreferences2.getString(str15, r110);
                                                                                                eVar6 = eVar5;
                                                                                                str12 = strB;
                                                                                                str14 = str2;
                                                                                                jSONObject6 = jSONObjectE;
                                                                                                str11 = str9;
                                                                                                str16 = str24;
                                                                                                OTLogger.a(str16, 3, str14 + string1112);
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string1112);
                                                                                                r14 = r110;
                                                                                            } else {
                                                                                                jSONObject6 = jSONObjectE;
                                                                                                str11 = str9;
                                                                                                eVar6 = eVar5;
                                                                                                str12 = strB;
                                                                                                r13 = r21;
                                                                                                str14 = str2;
                                                                                                str15 = str6;
                                                                                                str16 = str24;
                                                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                                } else {
                                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                                }
                                                                                                r14 = r13;
                                                                                                if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                                    r14 = r13;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        PreferenceManager.getDefaultSharedPreferences(context3);
                                                                                        C0167q c0167q16 = this.i;
                                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1112 = this.b;
                                                                                        c0167q16.getClass();
                                                                                        String string1113 = eVar1112.b().getString("OT_TEMPLATE_TYPE", r14);
                                                                                        zD = com.onetrust.otpublishers.headless.Internal.d.d(string1113);
                                                                                        r0 = string1113;
                                                                                        if (zD) {
                                                                                            r0 = r14;
                                                                                        }
                                                                                        if (C0167q.a((String) r0)) {
                                                                                            z3 = true;
                                                                                        } else {
                                                                                            z3 = true;
                                                                                            if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                                                                string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                                                                    z8 = Boolean.parseBoolean(string6);
                                                                                                }
                                                                                            }
                                                                                            b(str, z8);
                                                                                            r11 = r14;
                                                                                        }
                                                                                        z8 = false;
                                                                                        b(str, z8);
                                                                                        r11 = r14;
                                                                                    } else {
                                                                                        str11 = str9;
                                                                                        str12 = strB;
                                                                                        str13 = str26;
                                                                                        r11 = r21;
                                                                                        str14 = str2;
                                                                                        str15 = str6;
                                                                                        str16 = str24;
                                                                                        z3 = true;
                                                                                        jSONObject6 = jSONObjectE;
                                                                                    }
                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1113 = this.b;
                                                                                    context2 = this.a;
                                                                                    sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                                    z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                                    if (z4) {
                                                                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                            z5 = false;
                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                        } else {
                                                                                            z5 = false;
                                                                                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                        }
                                                                                        if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                        }
                                                                                    } else {
                                                                                        if (z4) {
                                                                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                        } else {
                                                                                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                        }
                                                                                        if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                                                            String string1114 = sharedPreferences.getString(str15, r11);
                                                                                            OTLogger.a(str16, 3, str14 + string1114);
                                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string1114);
                                                                                            z5 = false;
                                                                                        } else {
                                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                                z5 = false;
                                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                            } else {
                                                                                                z5 = false;
                                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                            }
                                                                                            if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    string4 = eVar1113.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                                                                        j = 0;
                                                                                    } else {
                                                                                        j = Long.parseLong(string4);
                                                                                    }
                                                                                    if (j == 0) {
                                                                                        z6 = z3;
                                                                                    } else {
                                                                                        z6 = z5;
                                                                                    }
                                                                                    a(str, z6);
                                                                                    jSONObject7 = new JSONObject(str);
                                                                                    if (jSONObject7.has(str4)) {
                                                                                        new K(this.a).a(jSONObject7);
                                                                                    }
                                                                                    JSONObject jSONObject27 = jSONObject6;
                                                                                    Q.a(this.c, jSONObject27);
                                                                                    SharedPreferences sharedPreferencesB7 = this.b.b();
                                                                                    boolean z18 = this.e;
                                                                                    JSONArray jSONArray11 = this.f;
                                                                                    JSONArray jSONArray12 = this.g;
                                                                                    this.i.getClass();
                                                                                    strOptString = jSONObject27.optString("IabType");
                                                                                    if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                                        z3 = z5;
                                                                                    }
                                                                                    C0167q.a(sharedPreferencesB7, z18, jSONArray11, jSONArray12, z3);
                                                                                    C0167q c0167q17 = this.i;
                                                                                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1114 = this.b;
                                                                                    c0167q17.getClass();
                                                                                    string5 = eVar1114.b().getString("OT_TEMPLATE_TYPE", r11);
                                                                                    if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                                                                        r12 = r11;
                                                                                    } else {
                                                                                        r12 = string5;
                                                                                    }
                                                                                    u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                                                                    if (z) {
                                                                                        c(this.c.i());
                                                                                        c();
                                                                                    }
                                                                                    return z2;
                                                                                }
                                                                            } else {
                                                                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                                            }
                                                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString(str23, Boolean.FALSE.toString()))) {
                                                                                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str6, r9));
                                                                                z9 = true;
                                                                            } else {
                                                                                z9 = false;
                                                                                hVar = null;
                                                                            }
                                                                            aVar = null;
                                                                            r9 = r9;
                                                                            str27 = str27;
                                                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                                                            jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                                                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                                                    boolean zOptBoolean2 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                        if (z9) {
                                                                                            sharedPreferences3 = hVar;
                                                                                        }
                                                                                    } else if (z9) {
                                                                                        sharedPreferences3 = hVar;
                                                                                    }
                                                                                    sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean2).apply();
                                                                                }
                                                                            }
                                                                            if (jSONObject11.has("CustomJSON")) {
                                                                                jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                                                if (jSONObject12.has("OverrideTheme")) {
                                                                                    String string22 = jSONObject12.getString("OverrideTheme");
                                                                                    str5 = str28;
                                                                                    OTLogger.a(str5, 4, "Mobile data, override theme = " + string22);
                                                                                    eVar10 = eVar2;
                                                                                    com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string22);
                                                                                } else {
                                                                                    eVar10 = eVar2;
                                                                                    str5 = str28;
                                                                                }
                                                                                if (z) {
                                                                                    JSONObject jSONObject28 = jSONObject11.getJSONObject("ucPurposesData");
                                                                                    O ucpHandler3 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                                    ucpHandler3.a(jSONObject28);
                                                                                    ucpHandler3.a();
                                                                                }
                                                                                new J(eVar10).a(jSONObject11);
                                                                                r10 = r9;
                                                                                str7 = str27;
                                                                            } else {
                                                                                eVar10 = eVar2;
                                                                                str5 = str28;
                                                                                if (z) {
                                                                                    JSONObject jSONObject29 = jSONObject11.getJSONObject("ucPurposesData");
                                                                                    O ucpHandler4 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                                    ucpHandler4.a(jSONObject29);
                                                                                    ucpHandler4.a();
                                                                                }
                                                                                new J(eVar10).a(jSONObject11);
                                                                                r10 = r9;
                                                                                str7 = str27;
                                                                            }
                                                                        } catch (JSONException e19) {
                                                                            e = e19;
                                                                        }
                                                                    } catch (JSONException e20) {
                                                                        e = e20;
                                                                        str26 = str26;
                                                                        str24 = str24;
                                                                        r9 = str27;
                                                                        str23 = str3;
                                                                        str5 = str28;
                                                                        str2 = str2;
                                                                        str24 = str24;
                                                                        str6 = str25;
                                                                        str27 = "OneTrust";
                                                                        C0159i.a(e, new StringBuilder("Error in parseMobileData , message = "), 4, str5);
                                                                        r10 = r9;
                                                                        str7 = str27;
                                                                        jSONObjectE = this.c.e();
                                                                        jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                                                                        if (jSONObjectOptJSONObject != null) {
                                                                            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                                        }
                                                                        jSONObject8 = new JSONObject(str);
                                                                        str8 = "domain";
                                                                        if (jSONObject8.has(str8)) {
                                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                                            String strOptString8 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                                                            C0167q c0167q18 = this.i;
                                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1115 = this.b;
                                                                            c0167q18.getClass();
                                                                            C0167q.a(eVar1115, strOptString8);
                                                                            this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                                                                        } else {
                                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                                        }
                                                                        if (jSONObject8.has(str4)) {
                                                                            zA = a(jSONObject8, z);
                                                                            b(jSONObject8);
                                                                            z2 = zA;
                                                                            str9 = str24;
                                                                        } else {
                                                                            str9 = str24;
                                                                            z2 = false;
                                                                        }
                                                                        strB = b();
                                                                        cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                                                        cVarB.getClass();
                                                                        if (strB != null) {
                                                                            if (!strB.isEmpty()) {
                                                                                cVarB.a = new JSONObject(strB);
                                                                            }
                                                                        }
                                                                        str10 = str7;
                                                                        C0153c.a(this.b, "OTT_PC_DATA", strB);
                                                                        if (z2) {
                                                                            string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                            cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                                                            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                            if (proxyDomainURLString.isEmpty()) {
                                                                                r20 = r10;
                                                                                oTResponse2 = oTResponse;
                                                                                c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                                                string2 = proxyDomainURLString;
                                                                                r20 = r20;
                                                                            } else {
                                                                                r20 = r10;
                                                                                oTResponse2 = oTResponse;
                                                                                c0162l = oTCallback;
                                                                            }
                                                                            cVar.a(string2, c0162l, oTResponse2);
                                                                            r21 = r20;
                                                                        } else {
                                                                            r21 = r10;
                                                                        }
                                                                        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                                                            jSONObject3 = new JSONObject(str);
                                                                            if (jSONObject3.has(str4)) {
                                                                                jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                                if (jSONObject4.has("OTTData")) {
                                                                                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                                    if (jSONObject5 instanceof JSONObject) {
                                                                                        string3 = jSONObject5.toString();
                                                                                    } else {
                                                                                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                                    }
                                                                                    r5 = string3;
                                                                                } else {
                                                                                    r5 = 0;
                                                                                }
                                                                            } else {
                                                                                r5 = r21;
                                                                            }
                                                                        } else {
                                                                            r5 = r21;
                                                                        }
                                                                        bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                                                        bVarB.getClass();
                                                                        if (r5 != 0) {
                                                                            if (!r5.isEmpty()) {
                                                                                bVarB.a = new JSONObject((String) r5);
                                                                            }
                                                                        }
                                                                        C0153c.a(this.b, "OT_OTT_DATA", r5);
                                                                        c(strB, this.c.d());
                                                                        a(str);
                                                                        if (this.c.c.b()) {
                                                                            OTLogger.a(str9, "setting vendors to object if empty");
                                                                            oTPublishersHeadlessSDK.reInitVendorArray();
                                                                        }
                                                                        C0166p.a(this.c, jSONObjectE);
                                                                        if (z) {
                                                                            context3 = this.a;
                                                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                            str13 = str26;
                                                                            sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                                                            z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                            if (z7) {
                                                                                jSONObject6 = jSONObjectE;
                                                                                str11 = str9;
                                                                                eVar6 = eVar5;
                                                                                str12 = strB;
                                                                                r13 = r21;
                                                                                str14 = str2;
                                                                                str15 = str6;
                                                                                str16 = str24;
                                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                } else {
                                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                }
                                                                                r14 = r13;
                                                                                if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                    r14 = r13;
                                                                                }
                                                                            } else {
                                                                                if (z7) {
                                                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                } else {
                                                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                }
                                                                                if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                                                    ?? r111 = r21;
                                                                                    str15 = str6;
                                                                                    String string1115 = sharedPreferences2.getString(str15, r111);
                                                                                    eVar6 = eVar5;
                                                                                    str12 = strB;
                                                                                    str14 = str2;
                                                                                    jSONObject6 = jSONObjectE;
                                                                                    str11 = str9;
                                                                                    str16 = str24;
                                                                                    OTLogger.a(str16, 3, str14 + string1115);
                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string1115);
                                                                                    r14 = r111;
                                                                                } else {
                                                                                    jSONObject6 = jSONObjectE;
                                                                                    str11 = str9;
                                                                                    eVar6 = eVar5;
                                                                                    str12 = strB;
                                                                                    r13 = r21;
                                                                                    str14 = str2;
                                                                                    str15 = str6;
                                                                                    str16 = str24;
                                                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                                    } else {
                                                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                                    }
                                                                                    r14 = r13;
                                                                                    if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                                        r14 = r13;
                                                                                    }
                                                                                }
                                                                            }
                                                                            PreferenceManager.getDefaultSharedPreferences(context3);
                                                                            C0167q c0167q19 = this.i;
                                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1116 = this.b;
                                                                            c0167q19.getClass();
                                                                            String string1116 = eVar1116.b().getString("OT_TEMPLATE_TYPE", r14);
                                                                            zD = com.onetrust.otpublishers.headless.Internal.d.d(string1116);
                                                                            r0 = string1116;
                                                                            if (zD) {
                                                                                r0 = r14;
                                                                            }
                                                                            if (C0167q.a((String) r0)) {
                                                                                z3 = true;
                                                                            } else {
                                                                                z3 = true;
                                                                                if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                                                    string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                                                        z8 = Boolean.parseBoolean(string6);
                                                                                    }
                                                                                }
                                                                                b(str, z8);
                                                                                r11 = r14;
                                                                            }
                                                                            z8 = false;
                                                                            b(str, z8);
                                                                            r11 = r14;
                                                                        } else {
                                                                            str11 = str9;
                                                                            str12 = strB;
                                                                            str13 = str26;
                                                                            r11 = r21;
                                                                            str14 = str2;
                                                                            str15 = str6;
                                                                            str16 = str24;
                                                                            z3 = true;
                                                                            jSONObject6 = jSONObjectE;
                                                                        }
                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1117 = this.b;
                                                                        context2 = this.a;
                                                                        sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                                        z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                        if (z4) {
                                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                z5 = false;
                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                            } else {
                                                                                z5 = false;
                                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                            }
                                                                            if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                            }
                                                                        } else {
                                                                            if (z4) {
                                                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                            } else {
                                                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                            }
                                                                            if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                                                String string1117 = sharedPreferences.getString(str15, r11);
                                                                                OTLogger.a(str16, 3, str14 + string1117);
                                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string1117);
                                                                                z5 = false;
                                                                            } else {
                                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                    z5 = false;
                                                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                                } else {
                                                                                    z5 = false;
                                                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                                }
                                                                                if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                                }
                                                                            }
                                                                        }
                                                                        string4 = eVar1117.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                                                        if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                                                            j = 0;
                                                                        } else {
                                                                            j = Long.parseLong(string4);
                                                                        }
                                                                        if (j == 0) {
                                                                            z6 = z3;
                                                                        } else {
                                                                            z6 = z5;
                                                                        }
                                                                        a(str, z6);
                                                                        jSONObject7 = new JSONObject(str);
                                                                        if (jSONObject7.has(str4)) {
                                                                            new K(this.a).a(jSONObject7);
                                                                        }
                                                                        JSONObject jSONObject210 = jSONObject6;
                                                                        Q.a(this.c, jSONObject210);
                                                                        SharedPreferences sharedPreferencesB8 = this.b.b();
                                                                        boolean z19 = this.e;
                                                                        JSONArray jSONArray13 = this.f;
                                                                        JSONArray jSONArray14 = this.g;
                                                                        this.i.getClass();
                                                                        strOptString = jSONObject210.optString("IabType");
                                                                        if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                            z3 = z5;
                                                                        }
                                                                        C0167q.a(sharedPreferencesB8, z19, jSONArray13, jSONArray14, z3);
                                                                        C0167q c0167q110 = this.i;
                                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1118 = this.b;
                                                                        c0167q110.getClass();
                                                                        string5 = eVar1118.b().getString("OT_TEMPLATE_TYPE", r11);
                                                                        if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                                                            r12 = r11;
                                                                        } else {
                                                                            r12 = string5;
                                                                        }
                                                                        u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                                                        if (z) {
                                                                            c(this.c.i());
                                                                            c();
                                                                        }
                                                                        return z2;
                                                                    }
                                                                } else {
                                                                    str24 = str24;
                                                                    r10 = str27;
                                                                    str23 = str3;
                                                                    str5 = str28;
                                                                    str2 = str2;
                                                                    str24 = str24;
                                                                    str6 = str25;
                                                                    str7 = "OneTrust";
                                                                }
                                                            } else {
                                                                str24 = str24;
                                                                r10 = str27;
                                                                str23 = str3;
                                                                str5 = str28;
                                                                str2 = str2;
                                                                str24 = str24;
                                                                str6 = str25;
                                                                str7 = "OneTrust";
                                                            }
                                                            jSONObjectE = this.c.e();
                                                            jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                                                            if (jSONObjectOptJSONObject != null) {
                                                                this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                            }
                                                            jSONObject8 = new JSONObject(str);
                                                            str8 = "domain";
                                                            if (jSONObject8.has(str8)) {
                                                                jSONObject2 = jSONObjectOptJSONObject;
                                                                String strOptString9 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                                                C0167q c0167q111 = this.i;
                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1119 = this.b;
                                                                c0167q111.getClass();
                                                                C0167q.a(eVar1119, strOptString9);
                                                                this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                                                            } else {
                                                                jSONObject2 = jSONObjectOptJSONObject;
                                                            }
                                                            if (jSONObject8.has(str4)) {
                                                                zA = a(jSONObject8, z);
                                                                b(jSONObject8);
                                                                z2 = zA;
                                                                str9 = str24;
                                                            } else {
                                                                str9 = str24;
                                                                z2 = false;
                                                            }
                                                            strB = b();
                                                            cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                                            cVarB.getClass();
                                                            if (strB != null) {
                                                                if (!strB.isEmpty()) {
                                                                    cVarB.a = new JSONObject(strB);
                                                                }
                                                            }
                                                            str10 = str7;
                                                            C0153c.a(this.b, "OTT_PC_DATA", strB);
                                                            if (z2) {
                                                                string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                                cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                                                proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                                if (proxyDomainURLString.isEmpty()) {
                                                                    r20 = r10;
                                                                    oTResponse2 = oTResponse;
                                                                    c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                                    string2 = proxyDomainURLString;
                                                                    r20 = r20;
                                                                } else {
                                                                    r20 = r10;
                                                                    oTResponse2 = oTResponse;
                                                                    c0162l = oTCallback;
                                                                }
                                                                cVar.a(string2, c0162l, oTResponse2);
                                                                r21 = r20;
                                                            } else {
                                                                r21 = r10;
                                                            }
                                                            if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                                                jSONObject3 = new JSONObject(str);
                                                                if (jSONObject3.has(str4)) {
                                                                    jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                    if (jSONObject4.has("OTTData")) {
                                                                        jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                        if (jSONObject5 instanceof JSONObject) {
                                                                            string3 = jSONObject5.toString();
                                                                        } else {
                                                                            string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                        }
                                                                        r5 = string3;
                                                                    } else {
                                                                        r5 = 0;
                                                                    }
                                                                } else {
                                                                    r5 = r21;
                                                                }
                                                            } else {
                                                                r5 = r21;
                                                            }
                                                            bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                                            bVarB.getClass();
                                                            if (r5 != 0) {
                                                                if (!r5.isEmpty()) {
                                                                    bVarB.a = new JSONObject((String) r5);
                                                                }
                                                            }
                                                            C0153c.a(this.b, "OT_OTT_DATA", r5);
                                                            c(strB, this.c.d());
                                                            a(str);
                                                            if (this.c.c.b()) {
                                                                OTLogger.a(str9, "setting vendors to object if empty");
                                                                oTPublishersHeadlessSDK.reInitVendorArray();
                                                            }
                                                            C0166p.a(this.c, jSONObjectE);
                                                            if (z) {
                                                                context3 = this.a;
                                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                                str13 = str26;
                                                                sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                                                z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                if (z7) {
                                                                    jSONObject6 = jSONObjectE;
                                                                    str11 = str9;
                                                                    eVar6 = eVar5;
                                                                    str12 = strB;
                                                                    r13 = r21;
                                                                    str14 = str2;
                                                                    str15 = str6;
                                                                    str16 = str24;
                                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                    } else {
                                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                    }
                                                                    r14 = r13;
                                                                    if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                        r14 = r13;
                                                                    }
                                                                } else {
                                                                    if (z7) {
                                                                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                    } else {
                                                                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                    }
                                                                    if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                                        ?? r112 = r21;
                                                                        str15 = str6;
                                                                        String string1118 = sharedPreferences2.getString(str15, r112);
                                                                        eVar6 = eVar5;
                                                                        str12 = strB;
                                                                        str14 = str2;
                                                                        jSONObject6 = jSONObjectE;
                                                                        str11 = str9;
                                                                        str16 = str24;
                                                                        OTLogger.a(str16, 3, str14 + string1118);
                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string1118);
                                                                        r14 = r112;
                                                                    } else {
                                                                        jSONObject6 = jSONObjectE;
                                                                        str11 = str9;
                                                                        eVar6 = eVar5;
                                                                        str12 = strB;
                                                                        r13 = r21;
                                                                        str14 = str2;
                                                                        str15 = str6;
                                                                        str16 = str24;
                                                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                        } else {
                                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                        }
                                                                        r14 = r13;
                                                                        if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                            r14 = r13;
                                                                        }
                                                                    }
                                                                }
                                                                PreferenceManager.getDefaultSharedPreferences(context3);
                                                                C0167q c0167q112 = this.i;
                                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11110 = this.b;
                                                                c0167q112.getClass();
                                                                String string1119 = eVar11110.b().getString("OT_TEMPLATE_TYPE", r14);
                                                                zD = com.onetrust.otpublishers.headless.Internal.d.d(string1119);
                                                                r0 = string1119;
                                                                if (zD) {
                                                                    r0 = r14;
                                                                }
                                                                if (C0167q.a((String) r0)) {
                                                                    z3 = true;
                                                                } else {
                                                                    z3 = true;
                                                                    if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                                        string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                                            z8 = Boolean.parseBoolean(string6);
                                                                        }
                                                                    }
                                                                    b(str, z8);
                                                                    r11 = r14;
                                                                }
                                                                z8 = false;
                                                                b(str, z8);
                                                                r11 = r14;
                                                            } else {
                                                                str11 = str9;
                                                                str12 = strB;
                                                                str13 = str26;
                                                                r11 = r21;
                                                                str14 = str2;
                                                                str15 = str6;
                                                                str16 = str24;
                                                                z3 = true;
                                                                jSONObject6 = jSONObjectE;
                                                            }
                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11111 = this.b;
                                                            context2 = this.a;
                                                            sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                            z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                            if (z4) {
                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                    z5 = false;
                                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    z5 = false;
                                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                }
                                                            } else {
                                                                if (z4) {
                                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                                    String string11110 = sharedPreferences.getString(str15, r11);
                                                                    OTLogger.a(str16, 3, str14 + string11110);
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string11110);
                                                                    z5 = false;
                                                                } else {
                                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                        z5 = false;
                                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                    } else {
                                                                        z5 = false;
                                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                    }
                                                                    if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                    }
                                                                }
                                                            }
                                                            string4 = eVar11111.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                                            if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                                                j = 0;
                                                            } else {
                                                                j = Long.parseLong(string4);
                                                            }
                                                            if (j == 0) {
                                                                z6 = z3;
                                                            } else {
                                                                z6 = z5;
                                                            }
                                                            a(str, z6);
                                                            jSONObject7 = new JSONObject(str);
                                                            if (jSONObject7.has(str4)) {
                                                                new K(this.a).a(jSONObject7);
                                                            }
                                                            JSONObject jSONObject211 = jSONObject6;
                                                            Q.a(this.c, jSONObject211);
                                                            SharedPreferences sharedPreferencesB9 = this.b.b();
                                                            boolean z110 = this.e;
                                                            JSONArray jSONArray15 = this.f;
                                                            JSONArray jSONArray16 = this.g;
                                                            this.i.getClass();
                                                            strOptString = jSONObject211.optString("IabType");
                                                            if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                                z3 = z5;
                                                            }
                                                            C0167q.a(sharedPreferencesB9, z110, jSONArray15, jSONArray16, z3);
                                                            C0167q c0167q113 = this.i;
                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11112 = this.b;
                                                            c0167q113.getClass();
                                                            string5 = eVar11112.b().getString("OT_TEMPLATE_TYPE", r11);
                                                            if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                                                r12 = r11;
                                                            } else {
                                                                r12 = string5;
                                                            }
                                                            u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                                            if (z) {
                                                                c(this.c.i());
                                                                c();
                                                            }
                                                            return z2;
                                                        }
                                                    } catch (Exception e21) {
                                                        e = e21;
                                                        str21 = "OT_ACTIVE_PROFILE_ID";
                                                        z = z;
                                                        eVar2 = eVar2;
                                                        str25 = str21;
                                                        str3 = "OT_ENABLE_MULTI_PROFILE";
                                                        str4 = "culture";
                                                        i = 6;
                                                        C0160j.a(e, new StringBuilder("error while parsing ott data "), i, str24);
                                                        jSONObject = new JSONObject();
                                                        jSONObjectE2 = this.c.e();
                                                        JSONObject jSONObjectC2 = this.c.c();
                                                        b("AlertNoticeText", jSONObject, jSONObjectE2);
                                                        b("AlertCloseText", jSONObject, jSONObjectE2);
                                                        b("AlertMoreInfoText", jSONObject, jSONObjectE2);
                                                        b("CookieSettingButtonText", jSONObject, jSONObjectE2);
                                                        b("AlertAllowCookiesText", jSONObject, jSONObjectE2);
                                                        b("BannerTitle", jSONObject, jSONObjectE2);
                                                        a("ForceConsent", jSONObject, jSONObjectE2);
                                                        b("BannerPosition", jSONObject, jSONObjectE2);
                                                        b("BannerCloseButtonText", jSONObject, jSONObjectE2);
                                                        a("showBannerCloseButton", jSONObject, jSONObjectE2);
                                                        b("AlertLayout", jSONObject, jSONObjectE2);
                                                        a("Flat", jSONObject, jSONObjectE2);
                                                        a("FloatingFlat", jSONObject, jSONObjectE2);
                                                        a("FloatingRoundedCorner", jSONObject, jSONObjectE2);
                                                        a("FloatingRoundedIcon", jSONObject, jSONObjectE2);
                                                        a("FloatingRounded", jSONObject, jSONObjectE2);
                                                        a("CenterRounded", jSONObject, jSONObjectE2);
                                                        b("BannerIABPartnersLink", jSONObject, jSONObjectE2);
                                                        b("BannerPurposeTitle", jSONObject, jSONObjectE2);
                                                        b("BannerPurposeDescription", jSONObject, jSONObjectE2);
                                                        b("BannerFeatureTitle", jSONObject, jSONObjectE2);
                                                        b("BannerFeatureDescription", jSONObject, jSONObjectE2);
                                                        b("BannerLink", jSONObject, jSONObjectE2);
                                                        b("BannerLinkText", jSONObject, jSONObjectE2);
                                                        a("BannerShowRejectAllButton", jSONObject, jSONObjectE2);
                                                        b("BannerRejectAllButtonText", jSONObject, jSONObjectE2);
                                                        a("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectE2);
                                                        b("BannerCustomCSS", jSONObject, jSONObjectC2);
                                                        b("BannerMPButtonColor", jSONObject, jSONObjectC2);
                                                        b("BannerMPButtonTextColor", jSONObject, jSONObjectC2);
                                                        b("TextColor", jSONObject, jSONObjectC2);
                                                        b("ButtonColor", jSONObject, jSONObjectC2);
                                                        b("ButtonTextColor", jSONObject, jSONObjectC2);
                                                        b("BackgroundColor", jSONObject, jSONObjectC2);
                                                        b("OptanonLogo", jSONObject, jSONObjectC2);
                                                        b("BannerLinksTextColor", jSONObject, jSONObjectC2);
                                                        a("ShowBannerAcceptButton", jSONObject, jSONObjectC2);
                                                        a("ShowBannerCookieSettings", jSONObject, jSONObjectC2);
                                                        a(jSONObject, jSONObjectE2);
                                                        b("BannerAdditionalDescription", jSONObject, jSONObjectE2);
                                                        b("BannerAdditionalDescPlacement", jSONObject, jSONObjectE2);
                                                        if (jSONObjectE2.has("ReconsentFrequencyDays")) {
                                                            jSONObject.put("ReconsentFrequencyDays", jSONObjectE2.getInt("ReconsentFrequencyDays"));
                                                        }
                                                        if (jSONObjectE2.has("IABReconsentFrequencyDays")) {
                                                            jSONObject.put("IABReconsentFrequencyDays", jSONObjectE2.getInt("IABReconsentFrequencyDays"));
                                                        }
                                                        b("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectE2);
                                                        b("BannerCloseButtonText", jSONObject, jSONObjectE2);
                                                        b("BannerLogoAriaLabel", jSONObject, jSONObjectE2);
                                                        if (jSONObject instanceof JSONObject) {
                                                            string = jSONObject.toString();
                                                        } else {
                                                            string = JSONObjectInstrumentation.toString(jSONObject);
                                                        }
                                                        this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
                                                        aVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b();
                                                        aVarB.getClass();
                                                        String str210 = "OneTrust";
                                                        if (string != null) {
                                                            if (!string.isEmpty()) {
                                                                aVarB.a = new JSONObject(string);
                                                            }
                                                        }
                                                        context = this.a;
                                                        jSONObject9 = new JSONObject(str);
                                                        if (jSONObject9.has(str4)) {
                                                            jSONObject10 = jSONObject9.getJSONObject(str4);
                                                            if (jSONObject10.has("MobileData")) {
                                                                jSONObject11 = jSONObject10.getJSONObject("MobileData");
                                                                I.a(context, jSONObject11);
                                                                str26 = str26;
                                                                str6 = null;
                                                                sharedPreferences3 = context.getSharedPreferences(str26.concat("OTT_DEFAULT_USER"), 0);
                                                                r9 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                                if (r9 != 0) {
                                                                    if (r9 != 0) {
                                                                        eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                                    } else {
                                                                        eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                                    }
                                                                    str23 = str3;
                                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar11.b().getString(str23, Boolean.FALSE.toString()))) {
                                                                        str17 = str27;
                                                                        str6 = str25;
                                                                        String string23 = sharedPreferences3.getString(str6, str17);
                                                                        str26 = str26;
                                                                        str19 = "OneTrust";
                                                                        str20 = str2;
                                                                        str2 = str20;
                                                                        str24 = str24;
                                                                        str24 = str24;
                                                                        OTLogger.a(str24, 3, str20 + string23);
                                                                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string23);
                                                                        z9 = true;
                                                                        hVar = null;
                                                                        r9 = str17;
                                                                        str27 = str19;
                                                                    }
                                                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                                                    jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                                            boolean zOptBoolean3 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                                if (z9) {
                                                                                    sharedPreferences3 = hVar;
                                                                                }
                                                                            } else if (z9) {
                                                                                sharedPreferences3 = hVar;
                                                                            }
                                                                            sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean3).apply();
                                                                        }
                                                                    }
                                                                    if (jSONObject11.has("CustomJSON")) {
                                                                        jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                                        if (jSONObject12.has("OverrideTheme")) {
                                                                            String string24 = jSONObject12.getString("OverrideTheme");
                                                                            str5 = str28;
                                                                            OTLogger.a(str5, 4, "Mobile data, override theme = " + string24);
                                                                            eVar10 = eVar2;
                                                                            com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string24);
                                                                        } else {
                                                                            eVar10 = eVar2;
                                                                            str5 = str28;
                                                                        }
                                                                        if (z) {
                                                                            JSONObject jSONObject212 = jSONObject11.getJSONObject("ucPurposesData");
                                                                            O ucpHandler5 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                            ucpHandler5.a(jSONObject212);
                                                                            ucpHandler5.a();
                                                                        }
                                                                        new J(eVar10).a(jSONObject11);
                                                                        r10 = r9;
                                                                        str7 = str27;
                                                                    } else {
                                                                        eVar10 = eVar2;
                                                                        str5 = str28;
                                                                        if (z) {
                                                                            JSONObject jSONObject213 = jSONObject11.getJSONObject("ucPurposesData");
                                                                            O ucpHandler6 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                            ucpHandler6.a(jSONObject213);
                                                                            ucpHandler6.a();
                                                                        }
                                                                        new J(eVar10).a(jSONObject11);
                                                                        r10 = r9;
                                                                        str7 = str27;
                                                                    }
                                                                } else {
                                                                    str23 = str3;
                                                                }
                                                                str26 = str26;
                                                                str24 = str24;
                                                                r9 = str27;
                                                                str2 = str2;
                                                                str24 = str24;
                                                                str6 = str25;
                                                                str27 = "OneTrust";
                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString(str23, Boolean.FALSE.toString()))) {
                                                                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str6, r9));
                                                                    z9 = true;
                                                                } else {
                                                                    z9 = false;
                                                                    hVar = null;
                                                                }
                                                                aVar = null;
                                                                r9 = r9;
                                                                str27 = str27;
                                                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                                                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                                        boolean zOptBoolean4 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                            if (z9) {
                                                                                sharedPreferences3 = hVar;
                                                                            }
                                                                        } else if (z9) {
                                                                            sharedPreferences3 = hVar;
                                                                        }
                                                                        sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean4).apply();
                                                                    }
                                                                }
                                                                if (jSONObject11.has("CustomJSON")) {
                                                                    jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                                    if (jSONObject12.has("OverrideTheme")) {
                                                                        String string25 = jSONObject12.getString("OverrideTheme");
                                                                        str5 = str28;
                                                                        OTLogger.a(str5, 4, "Mobile data, override theme = " + string25);
                                                                        eVar10 = eVar2;
                                                                        com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string25);
                                                                    } else {
                                                                        eVar10 = eVar2;
                                                                        str5 = str28;
                                                                    }
                                                                    if (z) {
                                                                        JSONObject jSONObject214 = jSONObject11.getJSONObject("ucPurposesData");
                                                                        O ucpHandler7 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                        ucpHandler7.a(jSONObject214);
                                                                        ucpHandler7.a();
                                                                    }
                                                                    new J(eVar10).a(jSONObject11);
                                                                    r10 = r9;
                                                                    str7 = str27;
                                                                } else {
                                                                    eVar10 = eVar2;
                                                                    str5 = str28;
                                                                    if (z) {
                                                                        JSONObject jSONObject215 = jSONObject11.getJSONObject("ucPurposesData");
                                                                        O ucpHandler8 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                        ucpHandler8.a(jSONObject215);
                                                                        ucpHandler8.a();
                                                                    }
                                                                    new J(eVar10).a(jSONObject11);
                                                                    r10 = r9;
                                                                    str7 = str27;
                                                                }
                                                            } else {
                                                                str24 = str24;
                                                                r10 = str27;
                                                                str23 = str3;
                                                                str5 = str28;
                                                                str2 = str2;
                                                                str24 = str24;
                                                                str6 = str25;
                                                                str7 = "OneTrust";
                                                            }
                                                        } else {
                                                            str24 = str24;
                                                            r10 = str27;
                                                            str23 = str3;
                                                            str5 = str28;
                                                            str2 = str2;
                                                            str24 = str24;
                                                            str6 = str25;
                                                            str7 = "OneTrust";
                                                        }
                                                        jSONObjectE = this.c.e();
                                                        jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                                                        if (jSONObjectOptJSONObject != null) {
                                                            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                                        }
                                                        jSONObject8 = new JSONObject(str);
                                                        str8 = "domain";
                                                        if (jSONObject8.has(str8)) {
                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                            String strOptString10 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                                            C0167q c0167q114 = this.i;
                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11113 = this.b;
                                                            c0167q114.getClass();
                                                            C0167q.a(eVar11113, strOptString10);
                                                            this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                                                        } else {
                                                            jSONObject2 = jSONObjectOptJSONObject;
                                                        }
                                                        if (jSONObject8.has(str4)) {
                                                            zA = a(jSONObject8, z);
                                                            b(jSONObject8);
                                                            z2 = zA;
                                                            str9 = str24;
                                                        } else {
                                                            str9 = str24;
                                                            z2 = false;
                                                        }
                                                        strB = b();
                                                        cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                                        cVarB.getClass();
                                                        if (strB != null) {
                                                            if (!strB.isEmpty()) {
                                                                cVarB.a = new JSONObject(strB);
                                                            }
                                                        }
                                                        str10 = str7;
                                                        C0153c.a(this.b, "OTT_PC_DATA", strB);
                                                        if (z2) {
                                                            string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                            cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                                            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                            if (proxyDomainURLString.isEmpty()) {
                                                                r20 = r10;
                                                                oTResponse2 = oTResponse;
                                                                c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                                string2 = proxyDomainURLString;
                                                                r20 = r20;
                                                            } else {
                                                                r20 = r10;
                                                                oTResponse2 = oTResponse;
                                                                c0162l = oTCallback;
                                                            }
                                                            cVar.a(string2, c0162l, oTResponse2);
                                                            r21 = r20;
                                                        } else {
                                                            r21 = r10;
                                                        }
                                                        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                                            jSONObject3 = new JSONObject(str);
                                                            if (jSONObject3.has(str4)) {
                                                                jSONObject4 = jSONObject3.getJSONObject(str4);
                                                                if (jSONObject4.has("OTTData")) {
                                                                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                                    if (jSONObject5 instanceof JSONObject) {
                                                                        string3 = jSONObject5.toString();
                                                                    } else {
                                                                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                    }
                                                                    r5 = string3;
                                                                } else {
                                                                    r5 = 0;
                                                                }
                                                            } else {
                                                                r5 = r21;
                                                            }
                                                        } else {
                                                            r5 = r21;
                                                        }
                                                        bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                                        bVarB.getClass();
                                                        if (r5 != 0) {
                                                            if (!r5.isEmpty()) {
                                                                bVarB.a = new JSONObject((String) r5);
                                                            }
                                                        }
                                                        C0153c.a(this.b, "OT_OTT_DATA", r5);
                                                        c(strB, this.c.d());
                                                        a(str);
                                                        if (this.c.c.b()) {
                                                            OTLogger.a(str9, "setting vendors to object if empty");
                                                            oTPublishersHeadlessSDK.reInitVendorArray();
                                                        }
                                                        C0166p.a(this.c, jSONObjectE);
                                                        if (z) {
                                                            context3 = this.a;
                                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                            str13 = str26;
                                                            sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                                            z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                            if (z7) {
                                                                jSONObject6 = jSONObjectE;
                                                                str11 = str9;
                                                                eVar6 = eVar5;
                                                                str12 = strB;
                                                                r13 = r21;
                                                                str14 = str2;
                                                                str15 = str6;
                                                                str16 = str24;
                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                r14 = r13;
                                                                if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                    r14 = r13;
                                                                }
                                                            } else {
                                                                if (z7) {
                                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                                    ?? r113 = r21;
                                                                    str15 = str6;
                                                                    String string11111 = sharedPreferences2.getString(str15, r113);
                                                                    eVar6 = eVar5;
                                                                    str12 = strB;
                                                                    str14 = str2;
                                                                    jSONObject6 = jSONObjectE;
                                                                    str11 = str9;
                                                                    str16 = str24;
                                                                    OTLogger.a(str16, 3, str14 + string11111);
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string11111);
                                                                    r14 = r113;
                                                                } else {
                                                                    jSONObject6 = jSONObjectE;
                                                                    str11 = str9;
                                                                    eVar6 = eVar5;
                                                                    str12 = strB;
                                                                    r13 = r21;
                                                                    str14 = str2;
                                                                    str15 = str6;
                                                                    str16 = str24;
                                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                                    } else {
                                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                                    }
                                                                    r14 = r13;
                                                                    if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                                        r14 = r13;
                                                                    }
                                                                }
                                                            }
                                                            PreferenceManager.getDefaultSharedPreferences(context3);
                                                            C0167q c0167q115 = this.i;
                                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11114 = this.b;
                                                            c0167q115.getClass();
                                                            String string11112 = eVar11114.b().getString("OT_TEMPLATE_TYPE", r14);
                                                            zD = com.onetrust.otpublishers.headless.Internal.d.d(string11112);
                                                            r0 = string11112;
                                                            if (zD) {
                                                                r0 = r14;
                                                            }
                                                            if (C0167q.a((String) r0)) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = true;
                                                                if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                                    string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                                        z8 = Boolean.parseBoolean(string6);
                                                                    }
                                                                }
                                                                b(str, z8);
                                                                r11 = r14;
                                                            }
                                                            z8 = false;
                                                            b(str, z8);
                                                            r11 = r14;
                                                        } else {
                                                            str11 = str9;
                                                            str12 = strB;
                                                            str13 = str26;
                                                            r11 = r21;
                                                            str14 = str2;
                                                            str15 = str6;
                                                            str16 = str24;
                                                            z3 = true;
                                                            jSONObject6 = jSONObjectE;
                                                        }
                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11115 = this.b;
                                                        context2 = this.a;
                                                        sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                                        z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                        if (z4) {
                                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                z5 = false;
                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                            } else {
                                                                z5 = false;
                                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                            }
                                                            if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                            }
                                                        } else {
                                                            if (z4) {
                                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                            } else {
                                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                            }
                                                            if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                                String string11113 = sharedPreferences.getString(str15, r11);
                                                                OTLogger.a(str16, 3, str14 + string11113);
                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string11113);
                                                                z5 = false;
                                                            } else {
                                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                    z5 = false;
                                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                                } else {
                                                                    z5 = false;
                                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                                }
                                                                if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                                }
                                                            }
                                                        }
                                                        string4 = eVar11115.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                                        if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                                            j = 0;
                                                        } else {
                                                            j = Long.parseLong(string4);
                                                        }
                                                        if (j == 0) {
                                                            z6 = z3;
                                                        } else {
                                                            z6 = z5;
                                                        }
                                                        a(str, z6);
                                                        jSONObject7 = new JSONObject(str);
                                                        if (jSONObject7.has(str4)) {
                                                            new K(this.a).a(jSONObject7);
                                                        }
                                                        JSONObject jSONObject216 = jSONObject6;
                                                        Q.a(this.c, jSONObject216);
                                                        SharedPreferences sharedPreferencesB10 = this.b.b();
                                                        boolean z111 = this.e;
                                                        JSONArray jSONArray17 = this.f;
                                                        JSONArray jSONArray18 = this.g;
                                                        this.i.getClass();
                                                        strOptString = jSONObject216.optString("IabType");
                                                        if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                                            z3 = z5;
                                                        }
                                                        C0167q.a(sharedPreferencesB10, z111, jSONArray17, jSONArray18, z3);
                                                        C0167q c0167q116 = this.i;
                                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11116 = this.b;
                                                        c0167q116.getClass();
                                                        string5 = eVar11116.b().getString("OT_TEMPLATE_TYPE", r11);
                                                        if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                                            r12 = r11;
                                                        } else {
                                                            r12 = string5;
                                                        }
                                                        u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                                        if (z) {
                                                            c(this.c.i());
                                                            c();
                                                        }
                                                        return z2;
                                                    }
                                                } else {
                                                    c0166p2 = c0166p;
                                                    sharedPreferencesB = sharedPreferencesB;
                                                    str21 = "OT_ACTIVE_PROFILE_ID";
                                                }
                                                Context context5 = this.a;
                                                com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = this.c;
                                                C0167q c0167q20 = this.i;
                                                if (jSONObject13.has("culture") || !jSONObject13.getJSONObject("culture").has("DomainData")) {
                                                    jSONObject17 = new JSONObject();
                                                } else {
                                                    jSONObject17 = jSONObject13.getJSONObject("culture").getJSONObject("DomainData");
                                                }
                                                c0167q20.getClass();
                                                strOptString2 = jSONObject17.optString("IabType");
                                                if (!"IAB2".equalsIgnoreCase(strOptString2) || "IAB2V2".equalsIgnoreCase(strOptString2)) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                z = z;
                                                str27 = "";
                                                str22 = "DomainData";
                                                str24 = str24;
                                                str28 = str28;
                                                str24 = str24;
                                                str2 = str2;
                                                str25 = str21;
                                                sharedPreferences4 = sharedPreferencesB;
                                                str3 = "OT_ENABLE_MULTI_PROFILE";
                                                str4 = "culture";
                                                i = 6;
                                                try {
                                                    c0166p2.a(sharedPreferences4, jSONObject13, context5, gVar, z10, z);
                                                    if (jSONObject13.has(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)) {
                                                        jSONObject19 = jSONObject13.getJSONObject(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                                                        SharedPreferences.Editor editorEdit4 = sharedPreferences4.edit();
                                                        if (jSONObject19 instanceof JSONObject) {
                                                            string13 = JSONObjectInstrumentation.toString(jSONObject19);
                                                        } else {
                                                            string13 = jSONObject19.toString();
                                                        }
                                                        editorEdit4.putString("OT_API_FETCH_STATUS_DATA", string13).apply();
                                                    }
                                                    if (z && jSONObject13.has("profile")) {
                                                        jSONObject18 = jSONObject13.getJSONObject("profile");
                                                        SharedPreferences.Editor editorEdit5 = sharedPreferences4.edit();
                                                        if (jSONObject18 instanceof JSONObject) {
                                                            string12 = JSONObjectInstrumentation.toString(jSONObject18);
                                                        } else {
                                                            string12 = jSONObject18.toString();
                                                        }
                                                        editorEdit5.putString("OT_PROFILE_DATA", string12).apply();
                                                    }
                                                } catch (Exception e22) {
                                                    e = e22;
                                                    C0160j.a(e, new StringBuilder("error while parsing ott data "), i, str24);
                                                }
                                            } else {
                                                z = z;
                                                str25 = "OT_ACTIVE_PROFILE_ID";
                                                eVar2 = eVar2;
                                                str27 = "";
                                                str22 = "DomainData";
                                                str24 = str24;
                                                str28 = str28;
                                                str24 = str24;
                                                str2 = str2;
                                                str3 = "OT_ENABLE_MULTI_PROFILE";
                                                str4 = "culture";
                                                i = 6;
                                            }
                                            jSONObject = new JSONObject();
                                            jSONObjectE2 = this.c.e();
                                            JSONObject jSONObjectC3 = this.c.c();
                                            b("AlertNoticeText", jSONObject, jSONObjectE2);
                                            b("AlertCloseText", jSONObject, jSONObjectE2);
                                            b("AlertMoreInfoText", jSONObject, jSONObjectE2);
                                            b("CookieSettingButtonText", jSONObject, jSONObjectE2);
                                            b("AlertAllowCookiesText", jSONObject, jSONObjectE2);
                                            b("BannerTitle", jSONObject, jSONObjectE2);
                                            a("ForceConsent", jSONObject, jSONObjectE2);
                                            b("BannerPosition", jSONObject, jSONObjectE2);
                                            b("BannerCloseButtonText", jSONObject, jSONObjectE2);
                                            a("showBannerCloseButton", jSONObject, jSONObjectE2);
                                            b("AlertLayout", jSONObject, jSONObjectE2);
                                            a("Flat", jSONObject, jSONObjectE2);
                                            a("FloatingFlat", jSONObject, jSONObjectE2);
                                            a("FloatingRoundedCorner", jSONObject, jSONObjectE2);
                                            a("FloatingRoundedIcon", jSONObject, jSONObjectE2);
                                            a("FloatingRounded", jSONObject, jSONObjectE2);
                                            a("CenterRounded", jSONObject, jSONObjectE2);
                                            b("BannerIABPartnersLink", jSONObject, jSONObjectE2);
                                            b("BannerPurposeTitle", jSONObject, jSONObjectE2);
                                            b("BannerPurposeDescription", jSONObject, jSONObjectE2);
                                            b("BannerFeatureTitle", jSONObject, jSONObjectE2);
                                            b("BannerFeatureDescription", jSONObject, jSONObjectE2);
                                            b("BannerLink", jSONObject, jSONObjectE2);
                                            b("BannerLinkText", jSONObject, jSONObjectE2);
                                            a("BannerShowRejectAllButton", jSONObject, jSONObjectE2);
                                            b("BannerRejectAllButtonText", jSONObject, jSONObjectE2);
                                            a("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectE2);
                                            b("BannerCustomCSS", jSONObject, jSONObjectC3);
                                            b("BannerMPButtonColor", jSONObject, jSONObjectC3);
                                            b("BannerMPButtonTextColor", jSONObject, jSONObjectC3);
                                            b("TextColor", jSONObject, jSONObjectC3);
                                            b("ButtonColor", jSONObject, jSONObjectC3);
                                            b("ButtonTextColor", jSONObject, jSONObjectC3);
                                            b("BackgroundColor", jSONObject, jSONObjectC3);
                                            b("OptanonLogo", jSONObject, jSONObjectC3);
                                            b("BannerLinksTextColor", jSONObject, jSONObjectC3);
                                            a("ShowBannerAcceptButton", jSONObject, jSONObjectC3);
                                            a("ShowBannerCookieSettings", jSONObject, jSONObjectC3);
                                            a(jSONObject, jSONObjectE2);
                                            b("BannerAdditionalDescription", jSONObject, jSONObjectE2);
                                            b("BannerAdditionalDescPlacement", jSONObject, jSONObjectE2);
                                            if (jSONObjectE2.has("ReconsentFrequencyDays")) {
                                                jSONObject.put("ReconsentFrequencyDays", jSONObjectE2.getInt("ReconsentFrequencyDays"));
                                            }
                                            if (jSONObjectE2.has("IABReconsentFrequencyDays")) {
                                                jSONObject.put("IABReconsentFrequencyDays", jSONObjectE2.getInt("IABReconsentFrequencyDays"));
                                            }
                                            b("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectE2);
                                            b("BannerCloseButtonText", jSONObject, jSONObjectE2);
                                            b("BannerLogoAriaLabel", jSONObject, jSONObjectE2);
                                            if (jSONObject instanceof JSONObject) {
                                                string = jSONObject.toString();
                                            } else {
                                                string = JSONObjectInstrumentation.toString(jSONObject);
                                            }
                                            this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
                                            aVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b();
                                            aVarB.getClass();
                                            String str211 = "OneTrust";
                                            if (string != null) {
                                                if (!string.isEmpty()) {
                                                    aVarB.a = new JSONObject(string);
                                                }
                                            }
                                            context = this.a;
                                            jSONObject9 = new JSONObject(str);
                                            if (jSONObject9.has(str4)) {
                                                jSONObject10 = jSONObject9.getJSONObject(str4);
                                                if (jSONObject10.has("MobileData")) {
                                                    jSONObject11 = jSONObject10.getJSONObject("MobileData");
                                                    I.a(context, jSONObject11);
                                                    str26 = str26;
                                                    str6 = null;
                                                    sharedPreferences3 = context.getSharedPreferences(str26.concat("OTT_DEFAULT_USER"), 0);
                                                    r9 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                    if (r9 != 0) {
                                                        if (r9 != 0) {
                                                            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                        } else {
                                                            eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                        }
                                                        str23 = str3;
                                                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar11.b().getString(str23, Boolean.FALSE.toString()))) {
                                                            str17 = str27;
                                                            str6 = str25;
                                                            String string26 = sharedPreferences3.getString(str6, str17);
                                                            str26 = str26;
                                                            str19 = "OneTrust";
                                                            str20 = str2;
                                                            str2 = str20;
                                                            str24 = str24;
                                                            str24 = str24;
                                                            OTLogger.a(str24, 3, str20 + string26);
                                                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string26);
                                                            z9 = true;
                                                            hVar = null;
                                                            r9 = str17;
                                                            str27 = str19;
                                                        }
                                                        new com.onetrust.otpublishers.headless.gpp.c(context);
                                                        jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                            jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                                boolean zOptBoolean5 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                                if (!com.onetrust.otpublishers.headless.cmp.g.a && z9) {
                                                                    sharedPreferences3 = aVar;
                                                                } else if (z9) {
                                                                    sharedPreferences3 = hVar;
                                                                }
                                                                sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean5).apply();
                                                            }
                                                        }
                                                        if (jSONObject11.has("CustomJSON")) {
                                                            jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                            if (jSONObject12.has("OverrideTheme")) {
                                                                String string27 = jSONObject12.getString("OverrideTheme");
                                                                str5 = str28;
                                                                OTLogger.a(str5, 4, "Mobile data, override theme = " + string27);
                                                                eVar10 = eVar2;
                                                                com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string27);
                                                            } else {
                                                                eVar10 = eVar2;
                                                                str5 = str28;
                                                            }
                                                            if (z) {
                                                                JSONObject jSONObject217 = jSONObject11.getJSONObject("ucPurposesData");
                                                                O ucpHandler9 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                ucpHandler9.a(jSONObject217);
                                                                ucpHandler9.a();
                                                            }
                                                            new J(eVar10).a(jSONObject11);
                                                            r10 = r9;
                                                            str7 = str27;
                                                        } else {
                                                            eVar10 = eVar2;
                                                            str5 = str28;
                                                            if (z) {
                                                                JSONObject jSONObject218 = jSONObject11.getJSONObject("ucPurposesData");
                                                                O ucpHandler10 = oTPublishersHeadlessSDK.getUcpHandler();
                                                                ucpHandler10.a(jSONObject218);
                                                                ucpHandler10.a();
                                                            }
                                                            new J(eVar10).a(jSONObject11);
                                                            r10 = r9;
                                                            str7 = str27;
                                                        }
                                                    } else {
                                                        str23 = str3;
                                                    }
                                                    str26 = str26;
                                                    str24 = str24;
                                                    r9 = str27;
                                                    str2 = str2;
                                                    str24 = str24;
                                                    str6 = str25;
                                                    str27 = "OneTrust";
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString(str23, Boolean.FALSE.toString()))) {
                                                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str6, r9));
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                        hVar = null;
                                                    }
                                                    aVar = null;
                                                    r9 = r9;
                                                    str27 = str27;
                                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                                    jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                            boolean zOptBoolean6 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                if (z9) {
                                                                    sharedPreferences3 = hVar;
                                                                }
                                                            } else if (z9) {
                                                                sharedPreferences3 = hVar;
                                                            }
                                                            sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean6).apply();
                                                        }
                                                    }
                                                    if (jSONObject11.has("CustomJSON")) {
                                                        jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                        if (jSONObject12.has("OverrideTheme")) {
                                                            String string28 = jSONObject12.getString("OverrideTheme");
                                                            str5 = str28;
                                                            OTLogger.a(str5, 4, "Mobile data, override theme = " + string28);
                                                            eVar10 = eVar2;
                                                            com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string28);
                                                        } else {
                                                            eVar10 = eVar2;
                                                            str5 = str28;
                                                        }
                                                        if (z) {
                                                            JSONObject jSONObject219 = jSONObject11.getJSONObject("ucPurposesData");
                                                            O ucpHandler11 = oTPublishersHeadlessSDK.getUcpHandler();
                                                            ucpHandler11.a(jSONObject219);
                                                            ucpHandler11.a();
                                                        }
                                                        new J(eVar10).a(jSONObject11);
                                                        r10 = r9;
                                                        str7 = str27;
                                                    } else {
                                                        eVar10 = eVar2;
                                                        str5 = str28;
                                                        if (z) {
                                                            JSONObject jSONObject2110 = jSONObject11.getJSONObject("ucPurposesData");
                                                            O ucpHandler12 = oTPublishersHeadlessSDK.getUcpHandler();
                                                            ucpHandler12.a(jSONObject2110);
                                                            ucpHandler12.a();
                                                        }
                                                        new J(eVar10).a(jSONObject11);
                                                        r10 = r9;
                                                        str7 = str27;
                                                    }
                                                } else {
                                                    str24 = str24;
                                                    r10 = str27;
                                                    str23 = str3;
                                                    str5 = str28;
                                                    str2 = str2;
                                                    str24 = str24;
                                                    str6 = str25;
                                                    str7 = "OneTrust";
                                                }
                                            } else {
                                                str24 = str24;
                                                r10 = str27;
                                                str23 = str3;
                                                str5 = str28;
                                                str2 = str2;
                                                str24 = str24;
                                                str6 = str25;
                                                str7 = "OneTrust";
                                            }
                                            jSONObjectE = this.c.e();
                                            jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                                            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("PAllowLI")) {
                                                this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                            }
                                            jSONObject8 = new JSONObject(str);
                                            str8 = "domain";
                                            if (jSONObject8.has(str8)) {
                                                jSONObject2 = jSONObjectOptJSONObject;
                                                String strOptString11 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                                C0167q c0167q117 = this.i;
                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11117 = this.b;
                                                c0167q117.getClass();
                                                C0167q.a(eVar11117, strOptString11);
                                                this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                                            } else {
                                                jSONObject2 = jSONObjectOptJSONObject;
                                            }
                                            if (jSONObject8.has(str4)) {
                                                zA = a(jSONObject8, z);
                                                b(jSONObject8);
                                                z2 = zA;
                                                str9 = str24;
                                            } else {
                                                str9 = str24;
                                                z2 = false;
                                            }
                                            strB = b();
                                            cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                            cVarB.getClass();
                                            if (strB != null) {
                                                if (!strB.isEmpty()) {
                                                    cVarB.a = new JSONObject(strB);
                                                }
                                            }
                                            str10 = str7;
                                            C0153c.a(this.b, "OTT_PC_DATA", strB);
                                            if (z2) {
                                                string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                                cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                                proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                                if (proxyDomainURLString.isEmpty()) {
                                                    r20 = r10;
                                                    oTResponse2 = oTResponse;
                                                    c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                    string2 = proxyDomainURLString;
                                                    r20 = r20;
                                                } else {
                                                    r20 = r10;
                                                    oTResponse2 = oTResponse;
                                                    c0162l = oTCallback;
                                                }
                                                cVar.a(string2, c0162l, oTResponse2);
                                                r21 = r20;
                                            } else {
                                                r21 = r10;
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                                jSONObject3 = new JSONObject(str);
                                                if (jSONObject3.has(str4)) {
                                                    jSONObject4 = jSONObject3.getJSONObject(str4);
                                                    if (jSONObject4.has("OTTData")) {
                                                        jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                        if (jSONObject5 instanceof JSONObject) {
                                                            string3 = jSONObject5.toString();
                                                        } else {
                                                            string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                        }
                                                        r5 = string3;
                                                    } else {
                                                        r5 = 0;
                                                    }
                                                } else {
                                                    r5 = r21;
                                                }
                                            } else {
                                                r5 = r21;
                                            }
                                            bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                            bVarB.getClass();
                                            if (r5 != 0) {
                                                if (!r5.isEmpty()) {
                                                    bVarB.a = new JSONObject((String) r5);
                                                }
                                            }
                                            C0153c.a(this.b, "OT_OTT_DATA", r5);
                                            c(strB, this.c.d());
                                            a(str);
                                            if (this.c.c.b()) {
                                                OTLogger.a(str9, "setting vendors to object if empty");
                                                oTPublishersHeadlessSDK.reInitVendorArray();
                                            }
                                            C0166p.a(this.c, jSONObjectE);
                                            if (z) {
                                                context3 = this.a;
                                                eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                                str13 = str26;
                                                sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                                z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                if (z7) {
                                                    jSONObject6 = jSONObjectE;
                                                    str11 = str9;
                                                    eVar6 = eVar5;
                                                    str12 = strB;
                                                    r13 = r21;
                                                    str14 = str2;
                                                    str15 = str6;
                                                    str16 = str24;
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    r14 = r13;
                                                    if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                        r14 = r13;
                                                    }
                                                } else {
                                                    if (z7) {
                                                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                        ?? r114 = r21;
                                                        str15 = str6;
                                                        String string11114 = sharedPreferences2.getString(str15, r114);
                                                        eVar6 = eVar5;
                                                        str12 = strB;
                                                        str14 = str2;
                                                        jSONObject6 = jSONObjectE;
                                                        str11 = str9;
                                                        str16 = str24;
                                                        OTLogger.a(str16, 3, str14 + string11114);
                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string11114);
                                                        r14 = r114;
                                                    } else {
                                                        jSONObject6 = jSONObjectE;
                                                        str11 = str9;
                                                        eVar6 = eVar5;
                                                        str12 = strB;
                                                        r13 = r21;
                                                        str14 = str2;
                                                        str15 = str6;
                                                        str16 = str24;
                                                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                        } else {
                                                            eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                        }
                                                        r14 = r13;
                                                        if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                            r14 = r13;
                                                        }
                                                    }
                                                }
                                                PreferenceManager.getDefaultSharedPreferences(context3);
                                                C0167q c0167q118 = this.i;
                                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11118 = this.b;
                                                c0167q118.getClass();
                                                String string11115 = eVar11118.b().getString("OT_TEMPLATE_TYPE", r14);
                                                zD = com.onetrust.otpublishers.headless.Internal.d.d(string11115);
                                                r0 = string11115;
                                                if (zD) {
                                                    r0 = r14;
                                                }
                                                if (C0167q.a((String) r0)) {
                                                    z3 = true;
                                                } else {
                                                    z3 = true;
                                                    if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                        string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                            z8 = Boolean.parseBoolean(string6);
                                                        }
                                                    }
                                                    b(str, z8);
                                                    r11 = r14;
                                                }
                                                z8 = false;
                                                b(str, z8);
                                                r11 = r14;
                                            } else {
                                                str11 = str9;
                                                str12 = strB;
                                                str13 = str26;
                                                r11 = r21;
                                                str14 = str2;
                                                str15 = str6;
                                                str16 = str24;
                                                z3 = true;
                                                jSONObject6 = jSONObjectE;
                                            }
                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar11119 = this.b;
                                            context2 = this.a;
                                            sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                            z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z4) {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    z5 = false;
                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    z5 = false;
                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                }
                                            } else {
                                                if (z4) {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                    String string11116 = sharedPreferences.getString(str15, r11);
                                                    OTLogger.a(str16, 3, str14 + string11116);
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string11116);
                                                    z5 = false;
                                                } else {
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        z5 = false;
                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        z5 = false;
                                                        eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                    }
                                                }
                                            }
                                            string4 = eVar11119.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                                j = 0;
                                            } else {
                                                j = Long.parseLong(string4);
                                            }
                                            if (j == 0) {
                                                z6 = z3;
                                            } else {
                                                z6 = z5;
                                            }
                                            a(str, z6);
                                            jSONObject7 = new JSONObject(str);
                                            if (jSONObject7.has(str4) && jSONObject7.getJSONObject(str4).has(str22)) {
                                                new K(this.a).a(jSONObject7);
                                            }
                                            JSONObject jSONObject2111 = jSONObject6;
                                            Q.a(this.c, jSONObject2111);
                                            SharedPreferences sharedPreferencesB11 = this.b.b();
                                            boolean z112 = this.e;
                                            JSONArray jSONArray19 = this.f;
                                            JSONArray jSONArray110 = this.g;
                                            this.i.getClass();
                                            strOptString = jSONObject2111.optString("IabType");
                                            if (!"IAB2".equalsIgnoreCase(strOptString) && !"IAB2V2".equalsIgnoreCase(strOptString)) {
                                                z3 = z5;
                                            }
                                            C0167q.a(sharedPreferencesB11, z112, jSONArray19, jSONArray110, z3);
                                            C0167q c0167q119 = this.i;
                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111110 = this.b;
                                            c0167q119.getClass();
                                            string5 = eVar111110.b().getString("OT_TEMPLATE_TYPE", r11);
                                            if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                                r12 = r11;
                                            } else {
                                                r12 = string5;
                                            }
                                            u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                            if (z) {
                                                c(this.c.i());
                                                c();
                                            }
                                            return z2;
                                        }
                                        str24 = "OTData";
                                        str2 = "activeprofileId = ";
                                        if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar2 = null;
                                            z11 = true;
                                        } else {
                                            aVar2 = null;
                                            z11 = false;
                                            hVar2 = null;
                                        }
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z11) {
                                                sharedPreferences5 = hVar2;
                                            }
                                        } else if (z11) {
                                            sharedPreferences5 = hVar2;
                                        }
                                        if (sharedPreferences5.contains("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS")) {
                                        }
                                        if (sharedPreferences5.contains("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS")) {
                                        }
                                        eVar = this.b;
                                        sharedPreferencesB = eVar.b();
                                        eVar2 = eVar;
                                        c0166p = new C0166p(this.b);
                                        if (str != null) {
                                            jSONObject13 = new JSONObject(str);
                                            if (jSONObject13.has("culture")) {
                                                C0166p.a("parsing and saving OTT data", "");
                                                jSONObject14 = jSONObject13.getJSONObject("culture");
                                                SharedPreferences.Editor editorEdit6 = sharedPreferencesB.edit();
                                                c0166p2 = c0166p;
                                                str21 = "OT_ACTIVE_PROFILE_ID";
                                                if (jSONObject14 instanceof JSONObject) {
                                                    string7 = jSONObject14.toString();
                                                } else {
                                                    string7 = JSONObjectInstrumentation.toString(jSONObject14);
                                                }
                                                editorEdit6.putString("OT_CULTURE_DATA", string7).apply();
                                                C0166p.a(sharedPreferencesB, jSONObject14, this.d);
                                                if (jSONObject14.has("CommonData")) {
                                                    jSONObject16 = jSONObject14.getJSONObject("CommonData");
                                                    SharedPreferences.Editor editorEdit7 = sharedPreferencesB.edit();
                                                    if (jSONObject16 instanceof JSONObject) {
                                                        string10 = jSONObject16.toString();
                                                    } else {
                                                        string10 = JSONObjectInstrumentation.toString(jSONObject16);
                                                    }
                                                    editorEdit7.putString("OTT_CULTURE_COMMON_DATA", string10).apply();
                                                    if (jSONObject16 instanceof JSONObject) {
                                                        string11 = jSONObject16.toString();
                                                    } else {
                                                        string11 = JSONObjectInstrumentation.toString(jSONObject16);
                                                    }
                                                    C0166p.a("common data : ", string11);
                                                }
                                                if (jSONObject14.has("MobileData")) {
                                                    jSONObject15 = jSONObject14.getJSONObject("MobileData");
                                                    SharedPreferences.Editor editorEdit8 = sharedPreferencesB.edit();
                                                    if (jSONObject15 instanceof JSONObject) {
                                                        string8 = jSONObject15.toString();
                                                    } else {
                                                        string8 = JSONObjectInstrumentation.toString(jSONObject15);
                                                    }
                                                    editorEdit8.putString("OT_MOBILE_DATA", string8).apply();
                                                    if (jSONObject15 instanceof JSONObject) {
                                                        string9 = jSONObject15.toString();
                                                    } else {
                                                        string9 = JSONObjectInstrumentation.toString(jSONObject15);
                                                    }
                                                    C0166p.a("mobile data json : ", string9);
                                                }
                                            } else {
                                                c0166p2 = c0166p;
                                                sharedPreferencesB = sharedPreferencesB;
                                                str21 = "OT_ACTIVE_PROFILE_ID";
                                            }
                                            Context context6 = this.a;
                                            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2 = this.c;
                                            C0167q c0167q21 = this.i;
                                            if (jSONObject13.has("culture")) {
                                                jSONObject17 = new JSONObject();
                                            } else {
                                                jSONObject17 = new JSONObject();
                                            }
                                            c0167q21.getClass();
                                            strOptString2 = jSONObject17.optString("IabType");
                                            if ("IAB2".equalsIgnoreCase(strOptString2)) {
                                                z10 = true;
                                            } else {
                                                z10 = true;
                                            }
                                            z = z;
                                            str27 = "";
                                            str22 = "DomainData";
                                            str24 = str24;
                                            str28 = str28;
                                            str24 = str24;
                                            str2 = str2;
                                            str25 = str21;
                                            sharedPreferences4 = sharedPreferencesB;
                                            str3 = "OT_ENABLE_MULTI_PROFILE";
                                            str4 = "culture";
                                            i = 6;
                                            c0166p2.a(sharedPreferences4, jSONObject13, context6, gVar2, z10, z);
                                            if (jSONObject13.has(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)) {
                                                jSONObject19 = jSONObject13.getJSONObject(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                                                SharedPreferences.Editor editorEdit9 = sharedPreferences4.edit();
                                                if (jSONObject19 instanceof JSONObject) {
                                                    string13 = jSONObject19.toString();
                                                } else {
                                                    string13 = JSONObjectInstrumentation.toString(jSONObject19);
                                                }
                                                editorEdit9.putString("OT_API_FETCH_STATUS_DATA", string13).apply();
                                            }
                                            if (z) {
                                                jSONObject18 = jSONObject13.getJSONObject("profile");
                                                SharedPreferences.Editor editorEdit10 = sharedPreferences4.edit();
                                                if (jSONObject18 instanceof JSONObject) {
                                                    string12 = jSONObject18.toString();
                                                } else {
                                                    string12 = JSONObjectInstrumentation.toString(jSONObject18);
                                                }
                                                editorEdit10.putString("OT_PROFILE_DATA", string12).apply();
                                            }
                                        } else {
                                            z = z;
                                            str25 = "OT_ACTIVE_PROFILE_ID";
                                            eVar2 = eVar2;
                                            str27 = "";
                                            str22 = "DomainData";
                                            str24 = str24;
                                            str28 = str28;
                                            str24 = str24;
                                            str2 = str2;
                                            str3 = "OT_ENABLE_MULTI_PROFILE";
                                            str4 = "culture";
                                            i = 6;
                                        }
                                        jSONObject = new JSONObject();
                                        jSONObjectE2 = this.c.e();
                                        JSONObject jSONObjectC4 = this.c.c();
                                        b("AlertNoticeText", jSONObject, jSONObjectE2);
                                        b("AlertCloseText", jSONObject, jSONObjectE2);
                                        b("AlertMoreInfoText", jSONObject, jSONObjectE2);
                                        b("CookieSettingButtonText", jSONObject, jSONObjectE2);
                                        b("AlertAllowCookiesText", jSONObject, jSONObjectE2);
                                        b("BannerTitle", jSONObject, jSONObjectE2);
                                        a("ForceConsent", jSONObject, jSONObjectE2);
                                        b("BannerPosition", jSONObject, jSONObjectE2);
                                        b("BannerCloseButtonText", jSONObject, jSONObjectE2);
                                        a("showBannerCloseButton", jSONObject, jSONObjectE2);
                                        b("AlertLayout", jSONObject, jSONObjectE2);
                                        a("Flat", jSONObject, jSONObjectE2);
                                        a("FloatingFlat", jSONObject, jSONObjectE2);
                                        a("FloatingRoundedCorner", jSONObject, jSONObjectE2);
                                        a("FloatingRoundedIcon", jSONObject, jSONObjectE2);
                                        a("FloatingRounded", jSONObject, jSONObjectE2);
                                        a("CenterRounded", jSONObject, jSONObjectE2);
                                        b("BannerIABPartnersLink", jSONObject, jSONObjectE2);
                                        b("BannerPurposeTitle", jSONObject, jSONObjectE2);
                                        b("BannerPurposeDescription", jSONObject, jSONObjectE2);
                                        b("BannerFeatureTitle", jSONObject, jSONObjectE2);
                                        b("BannerFeatureDescription", jSONObject, jSONObjectE2);
                                        b("BannerLink", jSONObject, jSONObjectE2);
                                        b("BannerLinkText", jSONObject, jSONObjectE2);
                                        a("BannerShowRejectAllButton", jSONObject, jSONObjectE2);
                                        b("BannerRejectAllButtonText", jSONObject, jSONObjectE2);
                                        a("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectE2);
                                        b("BannerCustomCSS", jSONObject, jSONObjectC4);
                                        b("BannerMPButtonColor", jSONObject, jSONObjectC4);
                                        b("BannerMPButtonTextColor", jSONObject, jSONObjectC4);
                                        b("TextColor", jSONObject, jSONObjectC4);
                                        b("ButtonColor", jSONObject, jSONObjectC4);
                                        b("ButtonTextColor", jSONObject, jSONObjectC4);
                                        b("BackgroundColor", jSONObject, jSONObjectC4);
                                        b("OptanonLogo", jSONObject, jSONObjectC4);
                                        b("BannerLinksTextColor", jSONObject, jSONObjectC4);
                                        a("ShowBannerAcceptButton", jSONObject, jSONObjectC4);
                                        a("ShowBannerCookieSettings", jSONObject, jSONObjectC4);
                                        a(jSONObject, jSONObjectE2);
                                        b("BannerAdditionalDescription", jSONObject, jSONObjectE2);
                                        b("BannerAdditionalDescPlacement", jSONObject, jSONObjectE2);
                                        if (jSONObjectE2.has("ReconsentFrequencyDays")) {
                                            jSONObject.put("ReconsentFrequencyDays", jSONObjectE2.getInt("ReconsentFrequencyDays"));
                                        }
                                        if (jSONObjectE2.has("IABReconsentFrequencyDays")) {
                                            jSONObject.put("IABReconsentFrequencyDays", jSONObjectE2.getInt("IABReconsentFrequencyDays"));
                                        }
                                        b("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectE2);
                                        b("BannerCloseButtonText", jSONObject, jSONObjectE2);
                                        b("BannerLogoAriaLabel", jSONObject, jSONObjectE2);
                                        if (jSONObject instanceof JSONObject) {
                                            string = jSONObject.toString();
                                        } else {
                                            string = JSONObjectInstrumentation.toString(jSONObject);
                                        }
                                        this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
                                        aVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b();
                                        aVarB.getClass();
                                        String str212 = "OneTrust";
                                        if (string != null) {
                                            if (!string.isEmpty()) {
                                                aVarB.a = new JSONObject(string);
                                            }
                                        }
                                        context = this.a;
                                        jSONObject9 = new JSONObject(str);
                                        if (jSONObject9.has(str4)) {
                                            jSONObject10 = jSONObject9.getJSONObject(str4);
                                            if (jSONObject10.has("MobileData")) {
                                                jSONObject11 = jSONObject10.getJSONObject("MobileData");
                                                I.a(context, jSONObject11);
                                                str26 = str26;
                                                str6 = null;
                                                sharedPreferences3 = context.getSharedPreferences(str26.concat("OTT_DEFAULT_USER"), 0);
                                                r9 = com.onetrust.otpublishers.headless.cmp.g.a;
                                                if (r9 != 0) {
                                                    if (r9 != 0) {
                                                        eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    str23 = str3;
                                                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar11.b().getString(str23, Boolean.FALSE.toString()))) {
                                                        str17 = str27;
                                                        str6 = str25;
                                                        String string29 = sharedPreferences3.getString(str6, str17);
                                                        str26 = str26;
                                                        str19 = "OneTrust";
                                                        str20 = str2;
                                                        str2 = str20;
                                                        str24 = str24;
                                                        str24 = str24;
                                                        OTLogger.a(str24, 3, str20 + string29);
                                                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string29);
                                                        z9 = true;
                                                        hVar = null;
                                                        r9 = str17;
                                                        str27 = str19;
                                                    }
                                                    new com.onetrust.otpublishers.headless.gpp.c(context);
                                                    jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                            boolean zOptBoolean7 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                                if (z9) {
                                                                    sharedPreferences3 = hVar;
                                                                }
                                                            } else if (z9) {
                                                                sharedPreferences3 = hVar;
                                                            }
                                                            sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean7).apply();
                                                        }
                                                    }
                                                    if (jSONObject11.has("CustomJSON")) {
                                                        jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                        if (jSONObject12.has("OverrideTheme")) {
                                                            String string210 = jSONObject12.getString("OverrideTheme");
                                                            str5 = str28;
                                                            OTLogger.a(str5, 4, "Mobile data, override theme = " + string210);
                                                            eVar10 = eVar2;
                                                            com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string210);
                                                        } else {
                                                            eVar10 = eVar2;
                                                            str5 = str28;
                                                        }
                                                        if (z) {
                                                            JSONObject jSONObject2112 = jSONObject11.getJSONObject("ucPurposesData");
                                                            O ucpHandler13 = oTPublishersHeadlessSDK.getUcpHandler();
                                                            ucpHandler13.a(jSONObject2112);
                                                            ucpHandler13.a();
                                                        }
                                                        new J(eVar10).a(jSONObject11);
                                                        r10 = r9;
                                                        str7 = str27;
                                                    } else {
                                                        eVar10 = eVar2;
                                                        str5 = str28;
                                                        if (z) {
                                                            JSONObject jSONObject2113 = jSONObject11.getJSONObject("ucPurposesData");
                                                            O ucpHandler14 = oTPublishersHeadlessSDK.getUcpHandler();
                                                            ucpHandler14.a(jSONObject2113);
                                                            ucpHandler14.a();
                                                        }
                                                        new J(eVar10).a(jSONObject11);
                                                        r10 = r9;
                                                        str7 = str27;
                                                    }
                                                } else {
                                                    str23 = str3;
                                                }
                                                str26 = str26;
                                                str24 = str24;
                                                r9 = str27;
                                                str2 = str2;
                                                str24 = str24;
                                                str6 = str25;
                                                str27 = "OneTrust";
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString(str23, Boolean.FALSE.toString()))) {
                                                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str6, r9));
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                    hVar = null;
                                                }
                                                aVar = null;
                                                r9 = r9;
                                                str27 = str27;
                                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                        boolean zOptBoolean8 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                            if (z9) {
                                                                sharedPreferences3 = hVar;
                                                            }
                                                        } else if (z9) {
                                                            sharedPreferences3 = hVar;
                                                        }
                                                        sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean8).apply();
                                                    }
                                                }
                                                if (jSONObject11.has("CustomJSON")) {
                                                    jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                    if (jSONObject12.has("OverrideTheme")) {
                                                        String string211 = jSONObject12.getString("OverrideTheme");
                                                        str5 = str28;
                                                        OTLogger.a(str5, 4, "Mobile data, override theme = " + string211);
                                                        eVar10 = eVar2;
                                                        com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string211);
                                                    } else {
                                                        eVar10 = eVar2;
                                                        str5 = str28;
                                                    }
                                                    if (z) {
                                                        JSONObject jSONObject2114 = jSONObject11.getJSONObject("ucPurposesData");
                                                        O ucpHandler15 = oTPublishersHeadlessSDK.getUcpHandler();
                                                        ucpHandler15.a(jSONObject2114);
                                                        ucpHandler15.a();
                                                    }
                                                    new J(eVar10).a(jSONObject11);
                                                    r10 = r9;
                                                    str7 = str27;
                                                } else {
                                                    eVar10 = eVar2;
                                                    str5 = str28;
                                                    if (z) {
                                                        JSONObject jSONObject2115 = jSONObject11.getJSONObject("ucPurposesData");
                                                        O ucpHandler16 = oTPublishersHeadlessSDK.getUcpHandler();
                                                        ucpHandler16.a(jSONObject2115);
                                                        ucpHandler16.a();
                                                    }
                                                    new J(eVar10).a(jSONObject11);
                                                    r10 = r9;
                                                    str7 = str27;
                                                }
                                            } else {
                                                str24 = str24;
                                                r10 = str27;
                                                str23 = str3;
                                                str5 = str28;
                                                str2 = str2;
                                                str24 = str24;
                                                str6 = str25;
                                                str7 = "OneTrust";
                                            }
                                        } else {
                                            str24 = str24;
                                            r10 = str27;
                                            str23 = str3;
                                            str5 = str28;
                                            str2 = str2;
                                            str24 = str24;
                                            str6 = str25;
                                            str7 = "OneTrust";
                                        }
                                        jSONObjectE = this.c.e();
                                        jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                                        if (jSONObjectOptJSONObject != null) {
                                            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                                        }
                                        jSONObject8 = new JSONObject(str);
                                        str8 = "domain";
                                        if (jSONObject8.has(str8)) {
                                            jSONObject2 = jSONObjectOptJSONObject;
                                            String strOptString12 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                            C0167q c0167q1110 = this.i;
                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111111 = this.b;
                                            c0167q1110.getClass();
                                            C0167q.a(eVar111111, strOptString12);
                                            this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                                        } else {
                                            jSONObject2 = jSONObjectOptJSONObject;
                                        }
                                        if (jSONObject8.has(str4)) {
                                            zA = a(jSONObject8, z);
                                            b(jSONObject8);
                                            z2 = zA;
                                            str9 = str24;
                                        } else {
                                            str9 = str24;
                                            z2 = false;
                                        }
                                        strB = b();
                                        cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                                        cVarB.getClass();
                                        if (strB != null) {
                                            if (!strB.isEmpty()) {
                                                cVarB.a = new JSONObject(strB);
                                            }
                                        }
                                        str10 = str7;
                                        C0153c.a(this.b, "OTT_PC_DATA", strB);
                                        if (z2) {
                                            string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                                            cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                                            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                                            if (proxyDomainURLString.isEmpty()) {
                                                r20 = r10;
                                                oTResponse2 = oTResponse;
                                                c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                                                string2 = proxyDomainURLString;
                                                r20 = r20;
                                            } else {
                                                r20 = r10;
                                                oTResponse2 = oTResponse;
                                                c0162l = oTCallback;
                                            }
                                            cVar.a(string2, c0162l, oTResponse2);
                                            r21 = r20;
                                        } else {
                                            r21 = r10;
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                                            jSONObject3 = new JSONObject(str);
                                            if (jSONObject3.has(str4)) {
                                                jSONObject4 = jSONObject3.getJSONObject(str4);
                                                if (jSONObject4.has("OTTData")) {
                                                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                                    if (jSONObject5 instanceof JSONObject) {
                                                        string3 = jSONObject5.toString();
                                                    } else {
                                                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                    }
                                                    r5 = string3;
                                                } else {
                                                    r5 = 0;
                                                }
                                            } else {
                                                r5 = r21;
                                            }
                                        } else {
                                            r5 = r21;
                                        }
                                        bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                                        bVarB.getClass();
                                        if (r5 != 0) {
                                            if (!r5.isEmpty()) {
                                                bVarB.a = new JSONObject((String) r5);
                                            }
                                        }
                                        C0153c.a(this.b, "OT_OTT_DATA", r5);
                                        c(strB, this.c.d());
                                        a(str);
                                        if (this.c.c.b()) {
                                            OTLogger.a(str9, "setting vendors to object if empty");
                                            oTPublishersHeadlessSDK.reInitVendorArray();
                                        }
                                        C0166p.a(this.c, jSONObjectE);
                                        if (z) {
                                            context3 = this.a;
                                            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                                            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                                            str13 = str26;
                                            sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                                            z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (z7) {
                                                jSONObject6 = jSONObjectE;
                                                str11 = str9;
                                                eVar6 = eVar5;
                                                str12 = strB;
                                                r13 = r21;
                                                str14 = str2;
                                                str15 = str6;
                                                str16 = str24;
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                }
                                                r14 = r13;
                                                if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                    r14 = r13;
                                                }
                                            } else {
                                                if (z7) {
                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                                    ?? r115 = r21;
                                                    str15 = str6;
                                                    String string11117 = sharedPreferences2.getString(str15, r115);
                                                    eVar6 = eVar5;
                                                    str12 = strB;
                                                    str14 = str2;
                                                    jSONObject6 = jSONObjectE;
                                                    str11 = str9;
                                                    str16 = str24;
                                                    OTLogger.a(str16, 3, str14 + string11117);
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string11117);
                                                    r14 = r115;
                                                } else {
                                                    jSONObject6 = jSONObjectE;
                                                    str11 = str9;
                                                    eVar6 = eVar5;
                                                    str12 = strB;
                                                    r13 = r21;
                                                    str14 = str2;
                                                    str15 = str6;
                                                    str16 = str24;
                                                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                                    } else {
                                                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                                    }
                                                    r14 = r13;
                                                    if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                                        r14 = r13;
                                                    }
                                                }
                                            }
                                            PreferenceManager.getDefaultSharedPreferences(context3);
                                            C0167q c0167q1111 = this.i;
                                            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111112 = this.b;
                                            c0167q1111.getClass();
                                            String string11118 = eVar111112.b().getString("OT_TEMPLATE_TYPE", r14);
                                            zD = com.onetrust.otpublishers.headless.Internal.d.d(string11118);
                                            r0 = string11118;
                                            if (zD) {
                                                r0 = r14;
                                            }
                                            if (C0167q.a((String) r0)) {
                                                z3 = true;
                                            } else {
                                                z3 = true;
                                                if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                                    string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                                        z8 = Boolean.parseBoolean(string6);
                                                    }
                                                }
                                                b(str, z8);
                                                r11 = r14;
                                            }
                                            z8 = false;
                                            b(str, z8);
                                            r11 = r14;
                                        } else {
                                            str11 = str9;
                                            str12 = strB;
                                            str13 = str26;
                                            r11 = r21;
                                            str14 = str2;
                                            str15 = str6;
                                            str16 = str24;
                                            z3 = true;
                                            jSONObject6 = jSONObjectE;
                                        }
                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111113 = this.b;
                                        context2 = this.a;
                                        sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                                        z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                                        if (z4) {
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                z5 = false;
                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                z5 = false;
                                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                            }
                                        } else {
                                            if (z4) {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                                                String string11119 = sharedPreferences.getString(str15, r11);
                                                OTLogger.a(str16, 3, str14 + string11119);
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string11119);
                                                z5 = false;
                                            } else {
                                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                    z5 = false;
                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    z5 = false;
                                                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                                                }
                                            }
                                        }
                                        string4 = eVar111113.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                                        if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                            j = 0;
                                        } else {
                                            j = Long.parseLong(string4);
                                        }
                                        if (j == 0) {
                                            z6 = z3;
                                        } else {
                                            z6 = z5;
                                        }
                                        a(str, z6);
                                        jSONObject7 = new JSONObject(str);
                                        if (jSONObject7.has(str4)) {
                                            new K(this.a).a(jSONObject7);
                                        }
                                        JSONObject jSONObject2116 = jSONObject6;
                                        Q.a(this.c, jSONObject2116);
                                        SharedPreferences sharedPreferencesB12 = this.b.b();
                                        boolean z113 = this.e;
                                        JSONArray jSONArray111 = this.f;
                                        JSONArray jSONArray112 = this.g;
                                        this.i.getClass();
                                        strOptString = jSONObject2116.optString("IabType");
                                        if (!"IAB2".equalsIgnoreCase(strOptString)) {
                                            z3 = z5;
                                        }
                                        C0167q.a(sharedPreferencesB12, z113, jSONArray111, jSONArray112, z3);
                                        C0167q c0167q1112 = this.i;
                                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111114 = this.b;
                                        c0167q1112.getClass();
                                        string5 = eVar111114.b().getString("OT_TEMPLATE_TYPE", r11);
                                        if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                                            r12 = r11;
                                        } else {
                                            r12 = string5;
                                        }
                                        u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                                        if (z) {
                                            c(this.c.i());
                                            c();
                                        }
                                        return z2;
                                    }
                                    str24 = "OTData";
                                    str2 = "activeprofileId = ";
                                    str24 = "OTCMP";
                                    jSONObject9 = new JSONObject(str);
                                    if (jSONObject9.has(str4)) {
                                        jSONObject10 = jSONObject9.getJSONObject(str4);
                                        if (jSONObject10.has("MobileData")) {
                                            jSONObject11 = jSONObject10.getJSONObject("MobileData");
                                            I.a(context, jSONObject11);
                                            str26 = str26;
                                            str6 = null;
                                            sharedPreferences3 = context.getSharedPreferences(str26.concat("OTT_DEFAULT_USER"), 0);
                                            r9 = com.onetrust.otpublishers.headless.cmp.g.a;
                                            if (r9 != 0) {
                                                if (r9 != 0) {
                                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } else {
                                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                                }
                                                str23 = str3;
                                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar11.b().getString(str23, Boolean.FALSE.toString()))) {
                                                    str17 = str27;
                                                    str6 = str25;
                                                    String string212 = sharedPreferences3.getString(str6, str17);
                                                    str26 = str26;
                                                    str19 = "OneTrust";
                                                    str20 = str2;
                                                    str2 = str20;
                                                    str24 = str24;
                                                    str24 = str24;
                                                    OTLogger.a(str24, 3, str20 + string212);
                                                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string212);
                                                    z9 = true;
                                                    hVar = null;
                                                    r9 = str17;
                                                    str27 = str19;
                                                }
                                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                        boolean zOptBoolean9 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                            if (z9) {
                                                                sharedPreferences3 = hVar;
                                                            }
                                                        } else if (z9) {
                                                            sharedPreferences3 = hVar;
                                                        }
                                                        sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean9).apply();
                                                    }
                                                }
                                                if (jSONObject11.has("CustomJSON")) {
                                                    jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                    if (jSONObject12.has("OverrideTheme")) {
                                                        String string213 = jSONObject12.getString("OverrideTheme");
                                                        str5 = str28;
                                                        OTLogger.a(str5, 4, "Mobile data, override theme = " + string213);
                                                        eVar10 = eVar2;
                                                        com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string213);
                                                    } else {
                                                        eVar10 = eVar2;
                                                        str5 = str28;
                                                    }
                                                    if (z) {
                                                        JSONObject jSONObject2117 = jSONObject11.getJSONObject("ucPurposesData");
                                                        O ucpHandler17 = oTPublishersHeadlessSDK.getUcpHandler();
                                                        ucpHandler17.a(jSONObject2117);
                                                        ucpHandler17.a();
                                                    }
                                                    new J(eVar10).a(jSONObject11);
                                                    r10 = r9;
                                                    str7 = str27;
                                                } else {
                                                    eVar10 = eVar2;
                                                    str5 = str28;
                                                    if (z) {
                                                        JSONObject jSONObject2118 = jSONObject11.getJSONObject("ucPurposesData");
                                                        O ucpHandler18 = oTPublishersHeadlessSDK.getUcpHandler();
                                                        ucpHandler18.a(jSONObject2118);
                                                        ucpHandler18.a();
                                                    }
                                                    new J(eVar10).a(jSONObject11);
                                                    r10 = r9;
                                                    str7 = str27;
                                                }
                                            } else {
                                                str23 = str3;
                                            }
                                            str26 = str26;
                                            str24 = str24;
                                            r9 = str27;
                                            str2 = str2;
                                            str24 = str24;
                                            str6 = str25;
                                            str27 = "OneTrust";
                                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString(str23, Boolean.FALSE.toString()))) {
                                                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str6, r9));
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                                hVar = null;
                                            }
                                            aVar = null;
                                            r9 = r9;
                                            str27 = str27;
                                            new com.onetrust.otpublishers.headless.gpp.c(context);
                                            jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                                    boolean zOptBoolean10 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                                        if (z9) {
                                                            sharedPreferences3 = hVar;
                                                        }
                                                    } else if (z9) {
                                                        sharedPreferences3 = hVar;
                                                    }
                                                    sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean10).apply();
                                                }
                                            }
                                            if (jSONObject11.has("CustomJSON")) {
                                                jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                                if (jSONObject12.has("OverrideTheme")) {
                                                    String string214 = jSONObject12.getString("OverrideTheme");
                                                    str5 = str28;
                                                    OTLogger.a(str5, 4, "Mobile data, override theme = " + string214);
                                                    eVar10 = eVar2;
                                                    com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string214);
                                                } else {
                                                    eVar10 = eVar2;
                                                    str5 = str28;
                                                }
                                                if (z) {
                                                    JSONObject jSONObject2119 = jSONObject11.getJSONObject("ucPurposesData");
                                                    O ucpHandler19 = oTPublishersHeadlessSDK.getUcpHandler();
                                                    ucpHandler19.a(jSONObject2119);
                                                    ucpHandler19.a();
                                                }
                                                new J(eVar10).a(jSONObject11);
                                                r10 = r9;
                                                str7 = str27;
                                            } else {
                                                eVar10 = eVar2;
                                                str5 = str28;
                                                if (z) {
                                                    JSONObject jSONObject21110 = jSONObject11.getJSONObject("ucPurposesData");
                                                    O ucpHandler110 = oTPublishersHeadlessSDK.getUcpHandler();
                                                    ucpHandler110.a(jSONObject21110);
                                                    ucpHandler110.a();
                                                }
                                                new J(eVar10).a(jSONObject11);
                                                r10 = r9;
                                                str7 = str27;
                                            }
                                        } else {
                                            str24 = str24;
                                            r10 = str27;
                                            str23 = str3;
                                            str5 = str28;
                                            str2 = str2;
                                            str24 = str24;
                                            str6 = str25;
                                            str7 = "OneTrust";
                                        }
                                    } else {
                                        str24 = str24;
                                        r10 = str27;
                                        str23 = str3;
                                        str5 = str28;
                                        str2 = str2;
                                        str24 = str24;
                                        str6 = str25;
                                        str7 = "OneTrust";
                                    }
                                } catch (JSONException e23) {
                                    e = e23;
                                }
                                jSONObject7 = new JSONObject(str);
                                if (jSONObject7.has(str4)) {
                                    new K(this.a).a(jSONObject7);
                                }
                            } catch (JSONException e24) {
                                OTLogger.c(str11, "Error on parsing ottWholeData. Error = " + e24.getMessage());
                            }
                            if (jSONObject8.has(str8)) {
                                jSONObject2 = jSONObjectOptJSONObject;
                                String strOptString13 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                                C0167q c0167q1113 = this.i;
                                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111115 = this.b;
                                c0167q1113.getClass();
                                C0167q.a(eVar111115, strOptString13);
                                this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                            } else {
                                jSONObject2 = jSONObjectOptJSONObject;
                            }
                            if (jSONObject8.has(str4)) {
                                zA = a(jSONObject8, z);
                                b(jSONObject8);
                                z2 = zA;
                                str9 = str24;
                            } else {
                                str9 = str24;
                                z2 = false;
                            }
                        } catch (JSONException e25) {
                            e = e25;
                            jSONObject2 = jSONObjectOptJSONObject;
                        }
                        jSONObject8 = new JSONObject(str);
                        str8 = "domain";
                    } catch (JSONException e26) {
                        e = e26;
                        jSONObject2 = jSONObjectOptJSONObject;
                        str8 = "domain";
                    }
                    c0166p = new C0166p(this.b);
                    if (str != null) {
                        jSONObject13 = new JSONObject(str);
                        if (jSONObject13.has("culture")) {
                            C0166p.a("parsing and saving OTT data", "");
                            jSONObject14 = jSONObject13.getJSONObject("culture");
                            SharedPreferences.Editor editorEdit11 = sharedPreferencesB.edit();
                            c0166p2 = c0166p;
                            str21 = "OT_ACTIVE_PROFILE_ID";
                            if (jSONObject14 instanceof JSONObject) {
                                string7 = jSONObject14.toString();
                            } else {
                                string7 = JSONObjectInstrumentation.toString(jSONObject14);
                            }
                            editorEdit11.putString("OT_CULTURE_DATA", string7).apply();
                            C0166p.a(sharedPreferencesB, jSONObject14, this.d);
                            if (jSONObject14.has("CommonData")) {
                                jSONObject16 = jSONObject14.getJSONObject("CommonData");
                                SharedPreferences.Editor editorEdit12 = sharedPreferencesB.edit();
                                if (jSONObject16 instanceof JSONObject) {
                                    string10 = jSONObject16.toString();
                                } else {
                                    string10 = JSONObjectInstrumentation.toString(jSONObject16);
                                }
                                editorEdit12.putString("OTT_CULTURE_COMMON_DATA", string10).apply();
                                if (jSONObject16 instanceof JSONObject) {
                                    string11 = jSONObject16.toString();
                                } else {
                                    string11 = JSONObjectInstrumentation.toString(jSONObject16);
                                }
                                C0166p.a("common data : ", string11);
                            }
                            if (jSONObject14.has("MobileData")) {
                                jSONObject15 = jSONObject14.getJSONObject("MobileData");
                                SharedPreferences.Editor editorEdit13 = sharedPreferencesB.edit();
                                if (jSONObject15 instanceof JSONObject) {
                                    string8 = jSONObject15.toString();
                                } else {
                                    string8 = JSONObjectInstrumentation.toString(jSONObject15);
                                }
                                editorEdit13.putString("OT_MOBILE_DATA", string8).apply();
                                if (jSONObject15 instanceof JSONObject) {
                                    string9 = jSONObject15.toString();
                                } else {
                                    string9 = JSONObjectInstrumentation.toString(jSONObject15);
                                }
                                C0166p.a("mobile data json : ", string9);
                            }
                        } else {
                            c0166p2 = c0166p;
                            sharedPreferencesB = sharedPreferencesB;
                            str21 = "OT_ACTIVE_PROFILE_ID";
                        }
                        Context context7 = this.a;
                        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar3 = this.c;
                        C0167q c0167q22 = this.i;
                        if (jSONObject13.has("culture")) {
                            jSONObject17 = new JSONObject();
                        } else {
                            jSONObject17 = new JSONObject();
                        }
                        c0167q22.getClass();
                        strOptString2 = jSONObject17.optString("IabType");
                        if ("IAB2".equalsIgnoreCase(strOptString2)) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        z = z;
                        str27 = "";
                        str22 = "DomainData";
                        str24 = str24;
                        str28 = str28;
                        str24 = str24;
                        str2 = str2;
                        str25 = str21;
                        sharedPreferences4 = sharedPreferencesB;
                        str3 = "OT_ENABLE_MULTI_PROFILE";
                        str4 = "culture";
                        i = 6;
                        c0166p2.a(sharedPreferences4, jSONObject13, context7, gVar3, z10, z);
                        if (jSONObject13.has(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)) {
                            jSONObject19 = jSONObject13.getJSONObject(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                            SharedPreferences.Editor editorEdit14 = sharedPreferences4.edit();
                            if (jSONObject19 instanceof JSONObject) {
                                string13 = jSONObject19.toString();
                            } else {
                                string13 = JSONObjectInstrumentation.toString(jSONObject19);
                            }
                            editorEdit14.putString("OT_API_FETCH_STATUS_DATA", string13).apply();
                        }
                        if (z) {
                            jSONObject18 = jSONObject13.getJSONObject("profile");
                            SharedPreferences.Editor editorEdit15 = sharedPreferences4.edit();
                            if (jSONObject18 instanceof JSONObject) {
                                string12 = jSONObject18.toString();
                            } else {
                                string12 = JSONObjectInstrumentation.toString(jSONObject18);
                            }
                            editorEdit15.putString("OT_PROFILE_DATA", string12).apply();
                        }
                    } else {
                        z = z;
                        str25 = "OT_ACTIVE_PROFILE_ID";
                        eVar2 = eVar2;
                        str27 = "";
                        str22 = "DomainData";
                        str24 = str24;
                        str28 = str28;
                        str24 = str24;
                        str2 = str2;
                        str3 = "OT_ENABLE_MULTI_PROFILE";
                        str4 = "culture";
                        i = 6;
                    }
                } catch (Exception e27) {
                    e = e27;
                    eVar2 = eVar2;
                    str3 = "OT_ENABLE_MULTI_PROFILE";
                    str4 = "culture";
                    i = 6;
                    C0160j.a(e, new StringBuilder("error while parsing ott data "), i, str24);
                    jSONObject = new JSONObject();
                    jSONObjectE2 = this.c.e();
                    JSONObject jSONObjectC5 = this.c.c();
                    b("AlertNoticeText", jSONObject, jSONObjectE2);
                    b("AlertCloseText", jSONObject, jSONObjectE2);
                    b("AlertMoreInfoText", jSONObject, jSONObjectE2);
                    b("CookieSettingButtonText", jSONObject, jSONObjectE2);
                    b("AlertAllowCookiesText", jSONObject, jSONObjectE2);
                    b("BannerTitle", jSONObject, jSONObjectE2);
                    a("ForceConsent", jSONObject, jSONObjectE2);
                    b("BannerPosition", jSONObject, jSONObjectE2);
                    b("BannerCloseButtonText", jSONObject, jSONObjectE2);
                    a("showBannerCloseButton", jSONObject, jSONObjectE2);
                    b("AlertLayout", jSONObject, jSONObjectE2);
                    a("Flat", jSONObject, jSONObjectE2);
                    a("FloatingFlat", jSONObject, jSONObjectE2);
                    a("FloatingRoundedCorner", jSONObject, jSONObjectE2);
                    a("FloatingRoundedIcon", jSONObject, jSONObjectE2);
                    a("FloatingRounded", jSONObject, jSONObjectE2);
                    a("CenterRounded", jSONObject, jSONObjectE2);
                    b("BannerIABPartnersLink", jSONObject, jSONObjectE2);
                    b("BannerPurposeTitle", jSONObject, jSONObjectE2);
                    b("BannerPurposeDescription", jSONObject, jSONObjectE2);
                    b("BannerFeatureTitle", jSONObject, jSONObjectE2);
                    b("BannerFeatureDescription", jSONObject, jSONObjectE2);
                    b("BannerLink", jSONObject, jSONObjectE2);
                    b("BannerLinkText", jSONObject, jSONObjectE2);
                    a("BannerShowRejectAllButton", jSONObject, jSONObjectE2);
                    b("BannerRejectAllButtonText", jSONObject, jSONObjectE2);
                    a("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectE2);
                    b("BannerCustomCSS", jSONObject, jSONObjectC5);
                    b("BannerMPButtonColor", jSONObject, jSONObjectC5);
                    b("BannerMPButtonTextColor", jSONObject, jSONObjectC5);
                    b("TextColor", jSONObject, jSONObjectC5);
                    b("ButtonColor", jSONObject, jSONObjectC5);
                    b("ButtonTextColor", jSONObject, jSONObjectC5);
                    b("BackgroundColor", jSONObject, jSONObjectC5);
                    b("OptanonLogo", jSONObject, jSONObjectC5);
                    b("BannerLinksTextColor", jSONObject, jSONObjectC5);
                    a("ShowBannerAcceptButton", jSONObject, jSONObjectC5);
                    a("ShowBannerCookieSettings", jSONObject, jSONObjectC5);
                    a(jSONObject, jSONObjectE2);
                    b("BannerAdditionalDescription", jSONObject, jSONObjectE2);
                    b("BannerAdditionalDescPlacement", jSONObject, jSONObjectE2);
                    if (jSONObjectE2.has("ReconsentFrequencyDays")) {
                        jSONObject.put("ReconsentFrequencyDays", jSONObjectE2.getInt("ReconsentFrequencyDays"));
                    }
                    if (jSONObjectE2.has("IABReconsentFrequencyDays")) {
                        jSONObject.put("IABReconsentFrequencyDays", jSONObjectE2.getInt("IABReconsentFrequencyDays"));
                    }
                    b("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectE2);
                    b("BannerCloseButtonText", jSONObject, jSONObjectE2);
                    b("BannerLogoAriaLabel", jSONObject, jSONObjectE2);
                    if (jSONObject instanceof JSONObject) {
                        string = jSONObject.toString();
                    } else {
                        string = JSONObjectInstrumentation.toString(jSONObject);
                    }
                    this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
                    aVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b();
                    aVarB.getClass();
                    String str213 = "OneTrust";
                    if (string != null) {
                        if (!string.isEmpty()) {
                            aVarB.a = new JSONObject(string);
                        }
                    }
                    context = this.a;
                    jSONObject9 = new JSONObject(str);
                    if (jSONObject9.has(str4)) {
                        jSONObject10 = jSONObject9.getJSONObject(str4);
                        if (jSONObject10.has("MobileData")) {
                            jSONObject11 = jSONObject10.getJSONObject("MobileData");
                            I.a(context, jSONObject11);
                            str26 = str26;
                            str6 = null;
                            sharedPreferences3 = context.getSharedPreferences(str26.concat("OTT_DEFAULT_USER"), 0);
                            r9 = com.onetrust.otpublishers.headless.cmp.g.a;
                            if (r9 != 0) {
                                if (r9 != 0) {
                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar11 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                                }
                                str23 = str3;
                                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar11.b().getString(str23, Boolean.FALSE.toString()))) {
                                    str17 = str27;
                                    str6 = str25;
                                    String string215 = sharedPreferences3.getString(str6, str17);
                                    str26 = str26;
                                    str19 = "OneTrust";
                                    str20 = str2;
                                    str2 = str20;
                                    str24 = str24;
                                    str24 = str24;
                                    OTLogger.a(str24, 3, str20 + string215);
                                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string215);
                                    z9 = true;
                                    hVar = null;
                                    r9 = str17;
                                    str27 = str19;
                                }
                                new com.onetrust.otpublishers.headless.gpp.c(context);
                                jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                        boolean zOptBoolean11 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                            if (z9) {
                                                sharedPreferences3 = hVar;
                                            }
                                        } else if (z9) {
                                            sharedPreferences3 = hVar;
                                        }
                                        sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean11).apply();
                                    }
                                }
                                if (jSONObject11.has("CustomJSON")) {
                                    jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                    if (jSONObject12.has("OverrideTheme")) {
                                        String string216 = jSONObject12.getString("OverrideTheme");
                                        str5 = str28;
                                        OTLogger.a(str5, 4, "Mobile data, override theme = " + string216);
                                        eVar10 = eVar2;
                                        com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string216);
                                    } else {
                                        eVar10 = eVar2;
                                        str5 = str28;
                                    }
                                    if (z) {
                                        JSONObject jSONObject21111 = jSONObject11.getJSONObject("ucPurposesData");
                                        O ucpHandler111 = oTPublishersHeadlessSDK.getUcpHandler();
                                        ucpHandler111.a(jSONObject21111);
                                        ucpHandler111.a();
                                    }
                                    new J(eVar10).a(jSONObject11);
                                    r10 = r9;
                                    str7 = str27;
                                } else {
                                    eVar10 = eVar2;
                                    str5 = str28;
                                    if (z) {
                                        JSONObject jSONObject21112 = jSONObject11.getJSONObject("ucPurposesData");
                                        O ucpHandler112 = oTPublishersHeadlessSDK.getUcpHandler();
                                        ucpHandler112.a(jSONObject21112);
                                        ucpHandler112.a();
                                    }
                                    new J(eVar10).a(jSONObject11);
                                    r10 = r9;
                                    str7 = str27;
                                }
                            } else {
                                str23 = str3;
                            }
                            str26 = str26;
                            str24 = str24;
                            r9 = str27;
                            str2 = str2;
                            str24 = str24;
                            str6 = str25;
                            str27 = "OneTrust";
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar9.b().getString(str23, Boolean.FALSE.toString()))) {
                                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString(str6, r9));
                                z9 = true;
                            } else {
                                z9 = false;
                                hVar = null;
                            }
                            aVar = null;
                            r9 = r9;
                            str27 = str27;
                            new com.onetrust.otpublishers.headless.gpp.c(context);
                            jSONObjectOptJSONObject2 = jSONObject11.optJSONObject("gppData");
                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                                jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject3)) {
                                    boolean zOptBoolean12 = jSONObjectOptJSONObject3.optBoolean("useGPPUSNational");
                                    if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                                        if (z9) {
                                            sharedPreferences3 = hVar;
                                        }
                                    } else if (z9) {
                                        sharedPreferences3 = hVar;
                                    }
                                    sharedPreferences3.edit().putBoolean("OT_USE_GPP_USNATIONAL", zOptBoolean12).apply();
                                }
                            }
                            if (jSONObject11.has("CustomJSON")) {
                                jSONObject12 = jSONObject11.getJSONObject("CustomJSON");
                                if (jSONObject12.has("OverrideTheme")) {
                                    String string217 = jSONObject12.getString("OverrideTheme");
                                    str5 = str28;
                                    OTLogger.a(str5, 4, "Mobile data, override theme = " + string217);
                                    eVar10 = eVar2;
                                    com.onetrust.otpublishers.headless.Internal.d.a(eVar10, string217);
                                } else {
                                    eVar10 = eVar2;
                                    str5 = str28;
                                }
                                if (z) {
                                    JSONObject jSONObject21113 = jSONObject11.getJSONObject("ucPurposesData");
                                    O ucpHandler113 = oTPublishersHeadlessSDK.getUcpHandler();
                                    ucpHandler113.a(jSONObject21113);
                                    ucpHandler113.a();
                                }
                                new J(eVar10).a(jSONObject11);
                                r10 = r9;
                                str7 = str27;
                            } else {
                                eVar10 = eVar2;
                                str5 = str28;
                                if (z) {
                                    JSONObject jSONObject21114 = jSONObject11.getJSONObject("ucPurposesData");
                                    O ucpHandler114 = oTPublishersHeadlessSDK.getUcpHandler();
                                    ucpHandler114.a(jSONObject21114);
                                    ucpHandler114.a();
                                }
                                new J(eVar10).a(jSONObject11);
                                r10 = r9;
                                str7 = str27;
                            }
                        } else {
                            str24 = str24;
                            r10 = str27;
                            str23 = str3;
                            str5 = str28;
                            str2 = str2;
                            str24 = str24;
                            str6 = str25;
                            str7 = "OneTrust";
                        }
                    } else {
                        str24 = str24;
                        r10 = str27;
                        str23 = str3;
                        str5 = str28;
                        str2 = str2;
                        str24 = str24;
                        str6 = str25;
                        str7 = "OneTrust";
                    }
                    jSONObjectE = this.c.e();
                    jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
                    if (jSONObjectOptJSONObject != null) {
                        this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
                    }
                    jSONObject8 = new JSONObject(str);
                    str8 = "domain";
                    if (jSONObject8.has(str8)) {
                        jSONObject2 = jSONObjectOptJSONObject;
                        String strOptString14 = jSONObject8.getJSONObject(str8).getJSONObject("ruleDetails").optString("type", r10);
                        C0167q c0167q1114 = this.i;
                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111116 = this.b;
                        c0167q1114.getClass();
                        C0167q.a(eVar111116, strOptString14);
                        this.c.a(jSONObject8.getJSONObject(str8).optBoolean("AuthenticatedConsent"));
                    } else {
                        jSONObject2 = jSONObjectOptJSONObject;
                    }
                    if (jSONObject8.has(str4)) {
                        zA = a(jSONObject8, z);
                        b(jSONObject8);
                        z2 = zA;
                        str9 = str24;
                    } else {
                        str9 = str24;
                        z2 = false;
                    }
                    strB = b();
                    cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
                    cVarB.getClass();
                    if (strB != null) {
                        if (!strB.isEmpty()) {
                            cVarB.a = new JSONObject(strB);
                        }
                    }
                    str10 = str7;
                    C0153c.a(this.b, "OTT_PC_DATA", strB);
                    if (z2) {
                        string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
                        cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
                        proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
                        if (proxyDomainURLString.isEmpty()) {
                            r20 = r10;
                            oTResponse2 = oTResponse;
                            c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                            string2 = proxyDomainURLString;
                            r20 = r20;
                        } else {
                            r20 = r10;
                            oTResponse2 = oTResponse;
                            c0162l = oTCallback;
                        }
                        cVar.a(string2, c0162l, oTResponse2);
                        r21 = r20;
                    } else {
                        r21 = r10;
                    }
                    if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
                        jSONObject3 = new JSONObject(str);
                        if (jSONObject3.has(str4)) {
                            jSONObject4 = jSONObject3.getJSONObject(str4);
                            if (jSONObject4.has("OTTData")) {
                                jSONObject5 = jSONObject4.getJSONObject("OTTData");
                                if (jSONObject5 instanceof JSONObject) {
                                    string3 = jSONObject5.toString();
                                } else {
                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                }
                                r5 = string3;
                            } else {
                                r5 = 0;
                            }
                        } else {
                            r5 = r21;
                        }
                    } else {
                        r5 = r21;
                    }
                    bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
                    bVarB.getClass();
                    if (r5 != 0) {
                        if (!r5.isEmpty()) {
                            bVarB.a = new JSONObject((String) r5);
                        }
                    }
                    C0153c.a(this.b, "OT_OTT_DATA", r5);
                    c(strB, this.c.d());
                    a(str);
                    if (this.c.c.b()) {
                        OTLogger.a(str9, "setting vendors to object if empty");
                        oTPublishersHeadlessSDK.reInitVendorArray();
                    }
                    C0166p.a(this.c, jSONObjectE);
                    if (z) {
                        context3 = this.a;
                        eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                        str13 = str26;
                        sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
                        z7 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z7) {
                            jSONObject6 = jSONObjectE;
                            str11 = str9;
                            eVar6 = eVar5;
                            str12 = strB;
                            r13 = r21;
                            str14 = str2;
                            str15 = str6;
                            str16 = str24;
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            r14 = r13;
                            if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                r14 = r13;
                            }
                        } else {
                            if (z7) {
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                                ?? r116 = r21;
                                str15 = str6;
                                String string111110 = sharedPreferences2.getString(str15, r116);
                                eVar6 = eVar5;
                                str12 = strB;
                                str14 = str2;
                                jSONObject6 = jSONObjectE;
                                str11 = str9;
                                str16 = str24;
                                OTLogger.a(str16, 3, str14 + string111110);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string111110);
                                r14 = r116;
                            } else {
                                jSONObject6 = jSONObjectE;
                                str11 = str9;
                                eVar6 = eVar5;
                                str12 = strB;
                                r13 = r21;
                                str14 = str2;
                                str15 = str6;
                                str16 = str24;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                                }
                                r14 = r13;
                                if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                                    r14 = r13;
                                }
                            }
                        }
                        PreferenceManager.getDefaultSharedPreferences(context3);
                        C0167q c0167q1115 = this.i;
                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111117 = this.b;
                        c0167q1115.getClass();
                        String string111111 = eVar111117.b().getString("OT_TEMPLATE_TYPE", r14);
                        zD = com.onetrust.otpublishers.headless.Internal.d.d(string111111);
                        r0 = string111111;
                        if (zD) {
                            r0 = r14;
                        }
                        if (C0167q.a((String) r0)) {
                            z3 = true;
                        } else {
                            z3 = true;
                            if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                                string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                                    z8 = Boolean.parseBoolean(string6);
                                }
                            }
                            b(str, z8);
                            r11 = r14;
                        }
                        z8 = false;
                        b(str, z8);
                        r11 = r14;
                    } else {
                        str11 = str9;
                        str12 = strB;
                        str13 = str26;
                        r11 = r21;
                        str14 = str2;
                        str15 = str6;
                        str16 = str24;
                        z3 = true;
                        jSONObject6 = jSONObjectE;
                    }
                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111118 = this.b;
                    context2 = this.a;
                    sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
                    z4 = com.onetrust.otpublishers.headless.cmp.g.a;
                    if (z4) {
                        if (com.onetrust.otpublishers.headless.cmp.g.a) {
                            z5 = false;
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z5 = false;
                            eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                        }
                    } else {
                        if (z4) {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                            String string111112 = sharedPreferences.getString(str15, r11);
                            OTLogger.a(str16, 3, str14 + string111112);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string111112);
                            z5 = false;
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                z5 = false;
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z5 = false;
                                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                            }
                        }
                    }
                    string4 = eVar111118.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                        j = 0;
                    } else {
                        j = Long.parseLong(string4);
                    }
                    if (j == 0) {
                        z6 = z3;
                    } else {
                        z6 = z5;
                    }
                    a(str, z6);
                    jSONObject7 = new JSONObject(str);
                    if (jSONObject7.has(str4)) {
                        new K(this.a).a(jSONObject7);
                    }
                    JSONObject jSONObject21115 = jSONObject6;
                    Q.a(this.c, jSONObject21115);
                    SharedPreferences sharedPreferencesB13 = this.b.b();
                    boolean z114 = this.e;
                    JSONArray jSONArray113 = this.f;
                    JSONArray jSONArray114 = this.g;
                    this.i.getClass();
                    strOptString = jSONObject21115.optString("IabType");
                    if (!"IAB2".equalsIgnoreCase(strOptString)) {
                        z3 = z5;
                    }
                    C0167q.a(sharedPreferencesB13, z114, jSONArray113, jSONArray114, z3);
                    C0167q c0167q1116 = this.i;
                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar111119 = this.b;
                    c0167q1116.getClass();
                    string5 = eVar111119.b().getString("OT_TEMPLATE_TYPE", r11);
                    if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                        r12 = r11;
                    } else {
                        r12 = string5;
                    }
                    u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
                    if (z) {
                        c(this.c.i());
                        c();
                    }
                    return z2;
                }
                sharedPreferencesB = eVar.b();
                eVar2 = eVar;
            } catch (Exception e28) {
                e = e28;
                eVar2 = eVar;
            }
            jSONObjectE2 = this.c.e();
            JSONObject jSONObjectC6 = this.c.c();
            b("AlertNoticeText", jSONObject, jSONObjectE2);
            b("AlertCloseText", jSONObject, jSONObjectE2);
            b("AlertMoreInfoText", jSONObject, jSONObjectE2);
            b("CookieSettingButtonText", jSONObject, jSONObjectE2);
            b("AlertAllowCookiesText", jSONObject, jSONObjectE2);
            b("BannerTitle", jSONObject, jSONObjectE2);
            a("ForceConsent", jSONObject, jSONObjectE2);
            b("BannerPosition", jSONObject, jSONObjectE2);
            b("BannerCloseButtonText", jSONObject, jSONObjectE2);
            a("showBannerCloseButton", jSONObject, jSONObjectE2);
            b("AlertLayout", jSONObject, jSONObjectE2);
            a("Flat", jSONObject, jSONObjectE2);
            a("FloatingFlat", jSONObject, jSONObjectE2);
            a("FloatingRoundedCorner", jSONObject, jSONObjectE2);
            a("FloatingRoundedIcon", jSONObject, jSONObjectE2);
            a("FloatingRounded", jSONObject, jSONObjectE2);
            a("CenterRounded", jSONObject, jSONObjectE2);
            b("BannerIABPartnersLink", jSONObject, jSONObjectE2);
            b("BannerPurposeTitle", jSONObject, jSONObjectE2);
            b("BannerPurposeDescription", jSONObject, jSONObjectE2);
            b("BannerFeatureTitle", jSONObject, jSONObjectE2);
            b("BannerFeatureDescription", jSONObject, jSONObjectE2);
            b("BannerLink", jSONObject, jSONObjectE2);
            b("BannerLinkText", jSONObject, jSONObjectE2);
            a("BannerShowRejectAllButton", jSONObject, jSONObjectE2);
            b("BannerRejectAllButtonText", jSONObject, jSONObjectE2);
            a("BannerSettingsButtonDisplayLink", jSONObject, jSONObjectE2);
            b("BannerCustomCSS", jSONObject, jSONObjectC6);
            b("BannerMPButtonColor", jSONObject, jSONObjectC6);
            b("BannerMPButtonTextColor", jSONObject, jSONObjectC6);
            b("TextColor", jSONObject, jSONObjectC6);
            b("ButtonColor", jSONObject, jSONObjectC6);
            b("ButtonTextColor", jSONObject, jSONObjectC6);
            b("BackgroundColor", jSONObject, jSONObjectC6);
            b("OptanonLogo", jSONObject, jSONObjectC6);
            b("BannerLinksTextColor", jSONObject, jSONObjectC6);
            a("ShowBannerAcceptButton", jSONObject, jSONObjectC6);
            a("ShowBannerCookieSettings", jSONObject, jSONObjectC6);
            a(jSONObject, jSONObjectE2);
            b("BannerAdditionalDescription", jSONObject, jSONObjectE2);
            b("BannerAdditionalDescPlacement", jSONObject, jSONObjectE2);
            if (jSONObjectE2.has("ReconsentFrequencyDays")) {
                jSONObject.put("ReconsentFrequencyDays", jSONObjectE2.getInt("ReconsentFrequencyDays"));
            }
            if (jSONObjectE2.has("IABReconsentFrequencyDays")) {
                jSONObject.put("IABReconsentFrequencyDays", jSONObjectE2.getInt("IABReconsentFrequencyDays"));
            }
            b("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObjectE2);
            b("BannerCloseButtonText", jSONObject, jSONObjectE2);
            b("BannerLogoAriaLabel", jSONObject, jSONObjectE2);
        } catch (JSONException e29) {
            C0159i.a(e29, new StringBuilder("Error on parsing preference center data. Error msg = "), i, str24);
        }
        c = 2;
        eVar = this.b;
        jSONObject = new JSONObject();
        if (jSONObject instanceof JSONObject) {
            string = jSONObject.toString();
        } else {
            string = JSONObjectInstrumentation.toString(jSONObject);
        }
        this.b.b().edit().putString("OTT_BANNER_DATA", string).apply();
        aVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.a.b();
        aVarB.getClass();
        String str214 = "OneTrust";
        if (string != null) {
            if (!string.isEmpty()) {
                aVarB.a = new JSONObject(string);
            }
        }
        context = this.a;
        jSONObjectE = this.c.e();
        jSONObjectOptJSONObject = jSONObjectE.optJSONObject("LegIntSettings");
        if (jSONObjectOptJSONObject != null) {
            this.h = jSONObjectOptJSONObject.optBoolean("PAllowLI");
        }
        strB = b();
        cVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.c.b();
        cVarB.getClass();
        if (strB != null) {
            if (!strB.isEmpty()) {
                cVarB.a = new JSONObject(strB);
            }
        }
        str10 = str7;
        C0153c.a(this.b, "OTT_PC_DATA", strB);
        if (z2) {
            string2 = new JSONObject(str).getJSONObject(str8).getJSONObject(this.c.n() ? "Iab2V2Data" : "IabV2Data").getString("globalVendorListUrl");
            cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(this.a);
            proxyDomainURLString = OTCustomConfigurator.getProxyDomainURLString(new OTProxyType.IABVendors(new URL(string2)));
            if (proxyDomainURLString.isEmpty()) {
                r20 = r10;
                oTResponse2 = oTResponse;
                c0162l = new C0162l(oTCallback, cVar, string2, oTResponse2);
                string2 = proxyDomainURLString;
                r20 = r20;
            } else {
                r20 = r10;
                oTResponse2 = oTResponse;
                c0162l = oTCallback;
            }
            cVar.a(string2, c0162l, oTResponse2);
            r21 = r20;
        } else {
            r21 = r10;
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            jSONObject3 = new JSONObject(str);
            if (jSONObject3.has(str4)) {
                jSONObject4 = jSONObject3.getJSONObject(str4);
                if (jSONObject4.has("OTTData")) {
                    jSONObject5 = jSONObject4.getJSONObject("OTTData");
                    if (jSONObject5 instanceof JSONObject) {
                        string3 = jSONObject5.toString();
                    } else {
                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                    }
                    r5 = string3;
                } else {
                    r5 = 0;
                }
            } else {
                r5 = r21;
            }
        } else {
            r5 = r21;
        }
        bVarB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.b.b();
        bVarB.getClass();
        if (r5 != 0) {
            if (!r5.isEmpty()) {
                bVarB.a = new JSONObject((String) r5);
            }
        }
        C0153c.a(this.b, "OT_OTT_DATA", r5);
        c(strB, this.c.d());
        a(str);
        if (this.c.c.b()) {
            OTLogger.a(str9, "setting vendors to object if empty");
            oTPublishersHeadlessSDK.reInitVendorArray();
        }
        C0166p.a(this.c, jSONObjectE);
        if (z) {
            context3 = this.a;
            eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
            str13 = str26;
            sharedPreferences2 = context3.getSharedPreferences(str13.concat("OTT_DEFAULT_USER"), 0);
            z7 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z7) {
                jSONObject6 = jSONObjectE;
                str11 = str9;
                eVar6 = eVar5;
                str12 = strB;
                r13 = r21;
                str14 = str2;
                str15 = str6;
                str16 = str24;
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                r14 = r13;
                if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                    r14 = r13;
                }
            } else {
                if (z7) {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar8 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar8.b(), str23)) {
                    ?? r117 = r21;
                    str15 = str6;
                    String string111113 = sharedPreferences2.getString(str15, r117);
                    eVar6 = eVar5;
                    str12 = strB;
                    str14 = str2;
                    jSONObject6 = jSONObjectE;
                    str11 = str9;
                    str16 = str24;
                    OTLogger.a(str16, 3, str14 + string111113);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences2, string111113);
                    r14 = r117;
                } else {
                    jSONObject6 = jSONObjectE;
                    str11 = str9;
                    eVar6 = eVar5;
                    str12 = strB;
                    r13 = r21;
                    str14 = str2;
                    str15 = str6;
                    str16 = str24;
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    r14 = r13;
                    if (C0158h.a(Boolean.FALSE, eVar7.b(), str23)) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences2, sharedPreferences2.getString(str15, r13));
                        r14 = r13;
                    }
                }
            }
            PreferenceManager.getDefaultSharedPreferences(context3);
            C0167q c0167q1117 = this.i;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1111110 = this.b;
            c0167q1117.getClass();
            String string111114 = eVar1111110.b().getString("OT_TEMPLATE_TYPE", r14);
            zD = com.onetrust.otpublishers.headless.Internal.d.d(string111114);
            r0 = string111114;
            if (zD) {
                r0 = r14;
            }
            if (C0167q.a((String) r0)) {
                z3 = true;
            } else {
                z3 = true;
                if (eVar6.b().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
                    string6 = eVar6.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                        z8 = Boolean.parseBoolean(string6);
                    }
                }
                b(str, z8);
                r11 = r14;
            }
            z8 = false;
            b(str, z8);
            r11 = r14;
        } else {
            str11 = str9;
            str12 = strB;
            str13 = str26;
            r11 = r21;
            str14 = str2;
            str15 = str6;
            str16 = str24;
            z3 = true;
            jSONObject6 = jSONObjectE;
        }
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1111111 = this.b;
        context2 = this.a;
        sharedPreferences = context2.getSharedPreferences(str13.concat(".OT_CMP_DEFAULT_USER"), 0);
        z4 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z4) {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                z5 = false;
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                z5 = false;
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
            }
        } else {
            if (z4) {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar4.b(), str23)) {
                String string111115 = sharedPreferences.getString(str15, r11);
                OTLogger.a(str16, 3, str14 + string111115);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string111115);
                z5 = false;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    z5 = false;
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z5 = false;
                    eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), str23)) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString(str15, r11));
                }
            }
        }
        string4 = eVar1111111.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
        if (com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
            j = 0;
        } else {
            j = Long.parseLong(string4);
        }
        if (j == 0) {
            z6 = z3;
        } else {
            z6 = z5;
        }
        a(str, z6);
        JSONObject jSONObject21116 = jSONObject6;
        Q.a(this.c, jSONObject21116);
        SharedPreferences sharedPreferencesB14 = this.b.b();
        boolean z115 = this.e;
        JSONArray jSONArray115 = this.f;
        JSONArray jSONArray116 = this.g;
        this.i.getClass();
        strOptString = jSONObject21116.optString("IabType");
        if (!"IAB2".equalsIgnoreCase(strOptString)) {
            z3 = z5;
        }
        C0167q.a(sharedPreferencesB14, z115, jSONArray115, jSONArray116, z3);
        C0167q c0167q1118 = this.i;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar1111112 = this.b;
        c0167q1118.getClass();
        string5 = eVar1111112.b().getString("OT_TEMPLATE_TYPE", r11);
        if (com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
            r12 = r11;
        } else {
            r12 = string5;
        }
        u.a(str12, C0167q.a((String) r12), jSONObject2, this.b, this.a);
        if (z) {
            c(this.c.i());
            c();
        }
        return z2;
    }

    public final void b(String str, boolean z) {
        if (z) {
            try {
                if (a(new JSONObject(str))) {
                    return;
                }
                new F(this.a).a();
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error while parsing ottWholeData, error = "), 6, "OTData");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    public final void c(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3 = null;
        try {
            if (jSONObject.has("prompts")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("prompts");
                if (jSONObject4.has("googleAd")) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("googleAd");
                    if (jSONObject5.has(OTVendorListMode.GENERAL)) {
                        jSONObject2 = jSONObject5.getJSONObject(OTVendorListMode.GENERAL);
                    } else {
                        jSONObject2 = null;
                    }
                } else {
                    jSONObject2 = null;
                }
                if (jSONObject2 != null) {
                    jSONObject3 = jSONObject2;
                }
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in  parse GoogleAddGeneralData , message = "), 4, "AppDataParser");
        }
        if (jSONObject3 != null) {
            try {
                if (jSONObject3.has("enableConsent") && jSONObject3.getBoolean("enableConsent") && com.onetrust.otpublishers.headless.Internal.d.g(this.a)) {
                    new B().b(this.a, jSONObject3);
                }
            } catch (JSONException e2) {
                C0159i.a(e2, new StringBuilder("Error on checking google add consent logging state. Error = "), 6, "GoogleAdInfo");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0274  */
    public final void d(JSONObject jSONObject) throws JSONException {
        String str;
        C0163m c0163m = this;
        String str2 = "UCPurposesDataHandler";
        String strOptString = "";
        String string = c0163m.b.b().getString("OT_UC_PURPOSES_UI_SERVER_DATA", "");
        JSONObject jSONObject2 = new JSONObject(c0163m.b.b().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", ""));
        JSONObject jSONObject3 = new JSONObject(c0163m.b.b().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", ""));
        String string2 = c0163m.b.b().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
        JSONObject jSONObject4 = new JSONObject();
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
            jSONObject4 = new JSONObject(string2);
        }
        JSONObject jSONObject5 = new JSONObject(string);
        if (jSONObject5.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject6 = jSONObject5.getJSONObject(OTVendorListMode.GENERAL);
            if (jSONObject6.has("show")) {
                strOptString = jSONObject6.optString("show");
            }
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.b(strOptString)) {
            OTLogger.a("OTData", 3, "UCP is not enabled from Admin UI for this app id!");
            return;
        }
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.has("profile")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("profile");
            if (jSONObject7.has("sync")) {
                JSONObject jSONObject8 = jSONObject7.getJSONObject("sync");
                if (jSONObject8.has("ucpreferences")) {
                    jSONArray = jSONObject8.getJSONArray("ucpreferences");
                }
            }
        }
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObject9 = jSONArray.getJSONObject(i);
            String string3 = jSONObject9.getString("id");
            String string4 = jSONObject9.getString(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
            JSONArray jSONArray2 = jSONObject9.getJSONArray("topics");
            JSONObject jSONObject10 = jSONObject9.getJSONObject("customPreferences");
            if (jSONObject2.has(string3)) {
                O o = new O(c0163m.a);
                boolean zEquals = string4.equals(ConstantsKt.DEVICE_STATUS_ACTIVE);
                try {
                    JSONObject jSONObjectOptJSONObject = o.d.optJSONObject(string3);
                    if (o.d.has(string3)) {
                        jSONObjectOptJSONObject.put("userConsentStatus", zEquals ? ConstantsKt.DEVICE_STATUS_ACTIVE : "OPT_OUT");
                    } else {
                        OTLogger.a(str2, 5, "Invalid ID passed to update UCP Consent values");
                    }
                    OTLogger.a(str2, 3, "Updated purpose object : " + o.d.optJSONObject(string3));
                    N.a(o.a, o.d, o.f, o.e);
                    o.b(o.d);
                } catch (JSONException e) {
                    C0159i.a(e, new StringBuilder("Error in updating consent for purposes :"), 6, str2);
                }
                JSONArray jSONArrayC = o.c(string3);
                for (int i2 = 0; i2 < jSONArrayC.length(); i2++) {
                    JSONObject jSONObject11 = jSONArrayC.getJSONObject(i2);
                    o.c(jSONObject11.optString("purposeTopicId"), jSONObject11.optString("id"), false);
                }
                if (jSONArray2.length() > 0) {
                    int i3 = 0;
                    while (i3 < jSONArray2.length()) {
                        String strOptString2 = jSONArray2.optString(i3);
                        String str3 = strOptString2 + string3;
                        JSONArray jSONArrayC2 = o.c(string3);
                        int i4 = i3;
                        String str4 = str2;
                        for (int i5 = 0; i5 < jSONArrayC2.length(); i5++) {
                            if (jSONArrayC2.getJSONObject(i5).getString("purposeTopicId").equals(str3) && jSONObject3.has(str3)) {
                                o.c(str3, strOptString2, true);
                            }
                        }
                        i3 = i4 + 1;
                        str2 = str4;
                    }
                }
                str = str2;
                if (jSONObject10.length() > 0) {
                    Iterator<String> itKeys = jSONObject10.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayB = o.b(next);
                        for (int i6 = 0; i6 < jSONArrayB.length(); i6++) {
                            JSONObject jSONObject12 = jSONArrayB.getJSONObject(i6);
                            o.b(jSONObject12.optString("customPreferenceId"), jSONObject12.optString("purposeOptionsId"), false);
                        }
                        JSONArray jSONArrayA = o.a(string3);
                        int i7 = 0;
                        while (i7 < jSONArrayA.length()) {
                            if (jSONArrayA.getJSONObject(i7).getString("id").equals(next) && string3.equals(jSONArrayA.getJSONObject(i7).getString("purposeId"))) {
                                JSONArray jSONArray3 = new JSONArray(jSONObject10.getString(next));
                                if (jSONArray3.length() > 0) {
                                    int i8 = 0;
                                    while (i8 < jSONArray3.length()) {
                                        String strOptString3 = jSONArray3.optString(i8);
                                        JSONArray jSONArray4 = jSONArrayA;
                                        JSONArray jSONArrayB2 = o.b(next);
                                        JSONArray jSONArray5 = jSONArray;
                                        int i9 = i8;
                                        int i10 = 0;
                                        while (i10 < jSONArrayB2.length()) {
                                            String str5 = strOptString3 + string3 + next;
                                            String str6 = strOptString3;
                                            if (jSONArrayB2.getJSONObject(i10).getString("purposeOptionsId").equals(str5) && jSONObject4.has(str5)) {
                                                o.b(next, str5, true);
                                            }
                                            i10++;
                                            strOptString3 = str6;
                                        }
                                        i8 = i9 + 1;
                                        jSONArrayA = jSONArray4;
                                        jSONArray = jSONArray5;
                                    }
                                }
                            }
                            i7++;
                            itKeys = itKeys;
                            jSONArrayA = jSONArrayA;
                            jSONArray = jSONArray;
                        }
                    }
                }
            } else {
                str = str2;
            }
            i++;
            c0163m = this;
            str2 = str;
            jSONArray = jSONArray;
        }
    }

    public final void b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("culture");
        if (jSONObject2.has("MobileData")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("MobileData");
            C0167q c0167q = this.i;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = this.b;
            c0167q.getClass();
            String string = eVar.b().getString("OT_TEMPLATE_TYPE", "");
            String str = com.onetrust.otpublishers.headless.Internal.d.d(string) ? "" : string;
            if (("IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str)) && !jSONObject3.optJSONObject("ccpaData").optBoolean("computeCCPA")) {
                new C0168s(this.a).c();
            }
        }
    }

    public final String b() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObjectC = this.c.c();
            JSONObject jSONObjectE = this.c.e();
            c(jSONObject, jSONObjectE);
            b(jSONObject, jSONObjectC);
            String string = this.b.b().getString("OTT_FORMATTED_DATA_TO_RETURN", null);
            if (string == null) {
                if (!(jSONObject instanceof JSONObject)) {
                    return jSONObject.toString();
                }
                return JSONObjectInstrumentation.toString(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject(string);
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = jSONObject2.getJSONObject("culture").getJSONObject("DomainData").getJSONArray("Groups");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray2)) {
                jSONObject.put("Groups", jSONArray);
            } else {
                for (int i = 0; i < jSONArray2.length(); i++) {
                    a(jSONArray, jSONArray2, i);
                    jSONObject.put("Groups", jSONArray);
                }
            }
            I.a(jSONArray, this.b.b());
            if (jSONObjectE.has("LegIntSettings") && !jSONObjectE.isNull("LegIntSettings")) {
                jSONObject.put("LegIntSettings", jSONObjectE.getJSONObject("LegIntSettings"));
            }
            return !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error on parsing preference center data. Error msg = "), 6, "OTData");
        }
    }

    public final void c() {
        String string = this.b.b().getString("OTT_CONSENT_STATUS", "");
        String string2 = this.b.b().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string3 = this.b.b().getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        try {
            JSONObject jSONObject = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                jSONObject = new JSONObject(string);
            }
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                JSONArray jSONArrayNames = new JSONObject(string2).names();
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                    for (int i = 0; i < jSONArrayNames.length(); i++) {
                        jSONObject.put(jSONArrayNames.getString(i), 1);
                    }
                }
            }
            new r(this.a).b(jSONObject);
            if (com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                return;
            }
            new r(this.a).a(new JSONObject(string3));
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("error while broadcasting default consent values : "), 6, "OTData");
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100 A[Catch: Exception -> 0x017b, TryCatch #1 {Exception -> 0x017b, blocks: (B:44:0x00f4, B:47:0x0100, B:49:0x0111, B:50:0x011c, B:52:0x012d, B:53:0x0132, B:54:0x016a, B:56:0x0170), top: B:72:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0111 A[Catch: Exception -> 0x017b, TryCatch #1 {Exception -> 0x017b, blocks: (B:44:0x00f4, B:47:0x0100, B:49:0x0111, B:50:0x011c, B:52:0x012d, B:53:0x0132, B:54:0x016a, B:56:0x0170), top: B:72:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x012d A[Catch: Exception -> 0x017b, TryCatch #1 {Exception -> 0x017b, blocks: (B:44:0x00f4, B:47:0x0100, B:49:0x0111, B:50:0x011c, B:52:0x012d, B:53:0x0132, B:54:0x016a, B:56:0x0170), top: B:72:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0170 A[Catch: Exception -> 0x017b, TRY_LEAVE, TryCatch #1 {Exception -> 0x017b, blocks: (B:44:0x00f4, B:47:0x0100, B:49:0x0111, B:50:0x011c, B:52:0x012d, B:53:0x0132, B:54:0x016a, B:56:0x0170), top: B:72:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x019d  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b7  */
    public final void c(String str, boolean z) {
        JSONObject jSONObject;
        String string;
        String string2;
        SharedPreferences sharedPreferencesB;
        JSONArray jSONArrayNames;
        String string3;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String string4;
        boolean zA;
        int i;
        C0163m c0163m = this;
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject8 = new JSONObject();
        try {
            JSONArray jSONArray3 = new JSONObject(str).getJSONArray("Groups");
            String string5 = c0163m.b.b().getString("OTT_CONSENT_LOG_DATA", "");
            String string6 = c0163m.b.b().getString("OT_CL_DEFAULT_PAYLOAD", "");
            try {
                String string7 = c0163m.b.b().getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", "");
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string5)) {
                    jSONObject5 = new JSONObject(string5);
                }
                JSONObject jSONObject9 = jSONObject5;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string6)) {
                    jSONObject6 = new JSONObject(string6);
                }
                JSONObject jSONObject10 = jSONObject6;
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string7)) {
                    jSONObject7 = new JSONObject(string7);
                }
                if (jSONObject9.has("consentPayload")) {
                    jSONArray = jSONObject9.getJSONObject("consentPayload").getJSONArray("purposes");
                }
                JSONArray jSONArray4 = jSONArray;
                JSONArray jSONArray5 = jSONObject10.has("consentPayload") ? jSONObject10.getJSONObject("consentPayload").getJSONArray("purposes") : jSONArray2;
                int i2 = 0;
                while (i2 < jSONArray3.length()) {
                    jSONObject = jSONObject4;
                    JSONObject jSONObject11 = jSONObject7;
                    try {
                        c0163m = this;
                        try {
                            c0163m.a(jSONObject, jSONObject11, jSONArray4, jSONArray5, jSONArray3.getJSONObject(i2), z, jSONObject8);
                            i2++;
                            jSONObject7 = jSONObject11;
                            jSONObject4 = jSONObject;
                        } catch (JSONException e) {
                            e = e;
                            C0159i.a(e, new StringBuilder("Error in saveValidUIGroups , message = "), 6, "OTData");
                            if (!c0163m.c.n()) {
                                sharedPreferencesB = c0163m.b.b();
                                try {
                                    jSONArrayNames = jSONObject.names();
                                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                                        string3 = sharedPreferencesB.getString("OT_GROUP_ID_OBJECT", "{}");
                                        jSONObject2 = new JSONObject();
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                            jSONObject2 = new JSONObject(string3.toLowerCase(Locale.ROOT));
                                        }
                                        jSONObject3 = new JSONObject();
                                        string4 = sharedPreferencesB.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                            jSONObject3 = new JSONObject(string4);
                                        }
                                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag groups type:" + jSONObject2);
                                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag consent groups:" + jSONObject3);
                                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                                        zA = sharedPreferencesB.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                                        for (i = 0; i < jSONArrayNames.length(); i++) {
                                            zA = a(sharedPreferencesB, jSONObject3, zA, jSONObject2, jSONArrayNames.getString(i));
                                        }
                                    }
                                } catch (Exception e2) {
                                    OTLogger.a("OTData", 6, "setGroupConfigChangedFlag template:" + e2);
                                }
                            }
                            SharedPreferences.Editor editorEdit = c0163m.b.b().edit();
                            if (jSONObject instanceof JSONObject) {
                                string = JSONObjectInstrumentation.toString(jSONObject);
                            } else {
                                string = jSONObject.toString();
                            }
                            editorEdit.putString("OT_UI_VALID_GROUP_IDS", string);
                            if (jSONObject8 instanceof JSONObject) {
                                string2 = JSONObjectInstrumentation.toString(jSONObject8);
                            } else {
                                string2 = jSONObject8.toString();
                            }
                            editorEdit.putString("OTT_ALWAYS_ACTIVE_GROUPS", string2);
                            editorEdit.apply();
                            OTLogger.a("OTData", 3, "Always Active categories = " + jSONObject8);
                        }
                    } catch (JSONException e3) {
                        e = e3;
                        c0163m = this;
                        C0159i.a(e, new StringBuilder("Error in saveValidUIGroups , message = "), 6, "OTData");
                        if (!c0163m.c.n()) {
                            sharedPreferencesB = c0163m.b.b();
                            jSONArrayNames = jSONObject.names();
                            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                                string3 = sharedPreferencesB.getString("OT_GROUP_ID_OBJECT", "{}");
                                jSONObject2 = new JSONObject();
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                    jSONObject2 = new JSONObject(string3.toLowerCase(Locale.ROOT));
                                }
                                jSONObject3 = new JSONObject();
                                string4 = sharedPreferencesB.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                                if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                                    jSONObject3 = new JSONObject(string4);
                                }
                                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag groups type:" + jSONObject2);
                                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag consent groups:" + jSONObject3);
                                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                                zA = sharedPreferencesB.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                                while (i < jSONArrayNames.length()) {
                                    zA = a(sharedPreferencesB, jSONObject3, zA, jSONObject2, jSONArrayNames.getString(i));
                                }
                            }
                        }
                        SharedPreferences.Editor editorEdit2 = c0163m.b.b().edit();
                        if (jSONObject instanceof JSONObject) {
                            string = jSONObject.toString();
                        } else {
                            string = JSONObjectInstrumentation.toString(jSONObject);
                        }
                        editorEdit2.putString("OT_UI_VALID_GROUP_IDS", string);
                        if (jSONObject8 instanceof JSONObject) {
                            string2 = jSONObject8.toString();
                        } else {
                            string2 = JSONObjectInstrumentation.toString(jSONObject8);
                        }
                        editorEdit2.putString("OTT_ALWAYS_ACTIVE_GROUPS", string2);
                        editorEdit2.apply();
                        OTLogger.a("OTData", 3, "Always Active categories = " + jSONObject8);
                    }
                }
                c0163m = this;
                jSONObject = jSONObject4;
                JSONObject jSONObject12 = jSONObject7;
                if (z) {
                    c0163m.a(jSONObject9, jSONObject10, jSONObject12, jSONArray4);
                }
            } catch (JSONException e4) {
                e = e4;
                c0163m = this;
                jSONObject = jSONObject4;
                C0159i.a(e, new StringBuilder("Error in saveValidUIGroups , message = "), 6, "OTData");
                if (!c0163m.c.n()) {
                    sharedPreferencesB = c0163m.b.b();
                    jSONArrayNames = jSONObject.names();
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                        string3 = sharedPreferencesB.getString("OT_GROUP_ID_OBJECT", "{}");
                        jSONObject2 = new JSONObject();
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                            jSONObject2 = new JSONObject(string3.toLowerCase(Locale.ROOT));
                        }
                        jSONObject3 = new JSONObject();
                        string4 = sharedPreferencesB.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                        if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                            jSONObject3 = new JSONObject(string4);
                        }
                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag groups type:" + jSONObject2);
                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag consent groups:" + jSONObject3);
                        OTLogger.a("OTData", 3, "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                        zA = sharedPreferencesB.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                        while (i < jSONArrayNames.length()) {
                            zA = a(sharedPreferencesB, jSONObject3, zA, jSONObject2, jSONArrayNames.getString(i));
                        }
                    }
                }
                SharedPreferences.Editor editorEdit3 = c0163m.b.b().edit();
                if (jSONObject instanceof JSONObject) {
                    string = jSONObject.toString();
                } else {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
                editorEdit3.putString("OT_UI_VALID_GROUP_IDS", string);
                if (jSONObject8 instanceof JSONObject) {
                    string2 = jSONObject8.toString();
                } else {
                    string2 = JSONObjectInstrumentation.toString(jSONObject8);
                }
                editorEdit3.putString("OTT_ALWAYS_ACTIVE_GROUPS", string2);
                editorEdit3.apply();
                OTLogger.a("OTData", 3, "Always Active categories = " + jSONObject8);
            }
        } catch (JSONException e5) {
            e = e5;
        }
        if (!c0163m.c.n()) {
            sharedPreferencesB = c0163m.b.b();
            jSONArrayNames = jSONObject.names();
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                string3 = sharedPreferencesB.getString("OT_GROUP_ID_OBJECT", "{}");
                jSONObject2 = new JSONObject();
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                    jSONObject2 = new JSONObject(string3.toLowerCase(Locale.ROOT));
                }
                jSONObject3 = new JSONObject();
                string4 = sharedPreferencesB.getString("OT_ALL_CONSENTED_GROUPS", "{}");
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                    jSONObject3 = new JSONObject(string4);
                }
                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag groups type:" + jSONObject2);
                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag consent groups:" + jSONObject3);
                OTLogger.a("OTData", 3, "setGroupConfigChangedFlag current groups:" + jSONArrayNames);
                zA = sharedPreferencesB.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false);
                while (i < jSONArrayNames.length()) {
                    zA = a(sharedPreferencesB, jSONObject3, zA, jSONObject2, jSONArrayNames.getString(i));
                }
            }
        }
        SharedPreferences.Editor editorEdit4 = c0163m.b.b().edit();
        if (jSONObject instanceof JSONObject) {
            string = jSONObject.toString();
        } else {
            string = JSONObjectInstrumentation.toString(jSONObject);
        }
        editorEdit4.putString("OT_UI_VALID_GROUP_IDS", string);
        if (jSONObject8 instanceof JSONObject) {
            string2 = jSONObject8.toString();
        } else {
            string2 = JSONObjectInstrumentation.toString(jSONObject8);
        }
        editorEdit4.putString("OTT_ALWAYS_ACTIVE_GROUPS", string2);
        editorEdit4.apply();
        OTLogger.a("OTData", 3, "Always Active categories = " + jSONObject8);
    }

    public static void c(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        b("MainText", jSONObject, jSONObject2);
        b("MainInfoText", jSONObject, jSONObject2);
        b("AboutText", jSONObject, jSONObject2);
        b("AboutLink", jSONObject, jSONObject2);
        b("AlwaysActiveText", jSONObject, jSONObject2);
        b("VendorLevelOptOut", jSONObject, jSONObject2);
        b("PreferenceCenterPosition", jSONObject, jSONObject2);
        b("PreferenceCenterConfirmText", jSONObject, jSONObject2);
        b("VendorListText", jSONObject, jSONObject2);
        b("PCGrpDescLinkPosition", jSONObject, jSONObject2);
        b("ThirdPartyCookieListText", jSONObject, jSONObject2);
        b("PreferenceCenterManagePreferencesText", jSONObject, jSONObject2);
        a("ShowPreferenceCenterCloseButton", jSONObject, jSONObject2);
        b("CloseText", jSONObject, jSONObject2);
        b("AddLinksToCookiepedia", jSONObject, jSONObject2);
        b("CookieListEnabled", jSONObject, jSONObject2);
        b("Center", jSONObject, jSONObject2);
        b("Panel", jSONObject, jSONObject2);
        b("Popup", jSONObject, jSONObject2);
        b("List", jSONObject, jSONObject2);
        b("Tab", jSONObject, jSONObject2);
        b("PCFirstPartyCookieListText", jSONObject, jSONObject2);
        b("PCViewCookiesText", jSONObject, jSONObject2);
        b("PCenterBackText", jSONObject, jSONObject2);
        b("PCenterVendorsListText", jSONObject, jSONObject2);
        b("PCIABVendorsText", jSONObject, jSONObject2);
        b("PCenterViewPrivacyPolicyText", jSONObject, jSONObject2);
        b("PCenterClearFiltersText", jSONObject, jSONObject2);
        b("PCenterApplyFiltersText", jSONObject, jSONObject2);
        b("PCenterAllowAllConsentText", jSONObject, jSONObject2);
        b("PCenterRejectAllButtonText", jSONObject, jSONObject2);
        a("PCenterShowRejectAllButton", jSONObject, jSONObject2);
        b("ConfirmText", jSONObject, jSONObject2);
        b("PCenterCookiesListText", jSONObject, jSONObject2);
        b("PCenterCancelFiltersText", jSONObject, jSONObject2);
        a("PCenterEnableAccordion", jSONObject, jSONObject2);
        a("IsIabEnabled", jSONObject, jSONObject2);
        b("PCGrpDescType", jSONObject, jSONObject2);
        b("PCVendorFullLegalText", jSONObject, jSONObject2);
        b("IabType", jSONObject, jSONObject2);
        b("PCenterVendorListDescText", jSONObject, jSONObject2);
        b("PCPrivacyLinkActionAriaLabel", jSONObject, jSONObject2);
        b("PCLogoScreenReader", jSONObject, jSONObject2);
        b("PCDSIDCopyAriaLabel", jSONObject, jSONObject2);
        b("CloseText", jSONObject, jSONObject2);
        b("PCenterVendorListSearch", jSONObject, jSONObject2);
        b("PCenterCookieListSearch", jSONObject, jSONObject2);
        b("PCenterVendorListFilterAria", jSONObject, jSONObject2);
        b("PCenterCookieListFilterAria", jSONObject, jSONObject2);
        b("PCVendorListFilterUnselectedAriaLabel", jSONObject, jSONObject2);
        b("PCVendorListFilterSelectedAriaLabel", jSONObject, jSONObject2);
        b("PCIllusText", jSONObject, jSONObject2);
        b("BannerCloseButtonText", jSONObject, jSONObject2);
        jSONObject.put("PCenterViewPrivacyPolicyText", jSONObject2.optString("PCenterViewPrivacyPolicyText", ""));
        jSONObject.put("PCenterVendorListLifespan", jSONObject2.optString("PCenterVendorListLifespan", ""));
        jSONObject.put("PCenterVendorListDisclosure", jSONObject2.optString("PCenterVendorListDisclosure", ""));
        jSONObject.put("PCenterVendorListNonCookieUsage", jSONObject2.optString("PCenterVendorListNonCookieUsage", ""));
        jSONObject.put("PCenterVendorListLifespanDay", jSONObject2.optString("PCenterVendorListLifespanDay", ""));
        jSONObject.put("PCenterVendorListLifespanDays", jSONObject2.optString("PCenterVendorListLifespanDays", ""));
        jSONObject.put("PCenterVendorListLifespanMonth", jSONObject2.optString("PCenterVendorListLifespanMonth", ""));
        jSONObject.put("PCenterVendorListLifespanMonths", jSONObject2.optString("PCenterVendorListLifespanMonths", ""));
        jSONObject.put("PCenterVendorListStorageIdentifier", jSONObject2.optString("PCenterVendorListStorageIdentifier", ""));
        jSONObject.put("PCenterVendorListStorageType", jSONObject2.optString("PCenterVendorListStorageType", ""));
        jSONObject.put("PCenterVendorListStorageDomain", jSONObject2.optString("PCenterVendorListStorageDomain", ""));
        jSONObject.put("PCenterVendorListStoragePurposes", jSONObject2.optString("PCenterVendorListStoragePurposes", ""));
        jSONObject.put("UseGoogleVendors", jSONObject2.optBoolean("UseGoogleVendors", false));
        jSONObject.put("PCVLSDomainsUsed", jSONObject2.optString("PCVLSDomainsUsed", ""));
        jSONObject.put("PCVLSUse", jSONObject2.optString("PCVLSUse", ""));
        jSONObject.put("PCVListDataDeclarationText", jSONObject2.optString("PCVListDataDeclarationText", ""));
        jSONObject.put("PCVListDataRetentionText", jSONObject2.optString("PCVListDataRetentionText", ""));
        jSONObject.put("PCVListStdRetentionText", jSONObject2.optString("PCVListStdRetentionText", ""));
        jSONObject.put("PCIABVendorLegIntClaimText", jSONObject2.optString("PCIABVendorLegIntClaimText", ""));
        jSONObject.put("SDKLanguageCode", E.d(jSONObject2));
        jSONObject.put("PCVendorsCountText", jSONObject2.optString("PCVendorsCountText", ""));
        jSONObject.put("PCVendorsCountFeatureText", jSONObject2.optString("PCVendorsCountFeatureText", ""));
        jSONObject.put("PCVendorsCountSpcFeatureText", jSONObject2.optString("PCVendorsCountSpcFeatureText", ""));
        jSONObject.put("PCVendorsCountSpcPurposeText", jSONObject2.optString("PCVendorsCountSpcPurposeText", ""));
    }

    public final void a(String str, boolean z) {
        if (z) {
            try {
                if (a(new JSONObject(str))) {
                    String strH = new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).h();
                    if (com.onetrust.otpublishers.headless.Internal.d.d(strH)) {
                        return;
                    }
                    new C0163m(this.a).a(new JSONObject(strH).getJSONArray("Groups"), false, new JSONObject());
                }
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on cleanUpIabIfPurposeIfConsentExpired, error: "), 6, "OTData");
            }
        }
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject3, boolean z, JSONObject jSONObject4) throws JSONException {
        String str;
        if (jSONObject3.has("CustomGroupId")) {
            String string = jSONObject3.getString("CustomGroupId");
            if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                return;
            }
            jSONObject.put(string.toLowerCase(Locale.ENGLISH), -1);
            if (jSONObject3.getString("Status").contains("always")) {
                jSONObject4.put(string, jSONObject3.getString("Status"));
            }
            if (jSONObject3.has("SubGroups")) {
                JSONArray jSONArray3 = jSONObject3.getJSONArray("SubGroups");
                for (int i = 0; i < jSONArray3.length(); i++) {
                    JSONObject jSONObject5 = jSONArray3.getJSONObject(i);
                    if (jSONObject5.has("CustomGroupId")) {
                        String string2 = jSONObject5.getString("CustomGroupId");
                        jSONObject.put(string2.toLowerCase(Locale.ENGLISH), -1);
                        if (jSONObject5.getString("Status").contains("always")) {
                            jSONObject4.put(string2, jSONObject5.getString("Status"));
                        }
                    }
                }
            }
            if (z && jSONObject3.optString("Parent").isEmpty() && jSONObject3.getJSONArray("FirstPartyCookies").length() == 0 && !com.onetrust.otpublishers.headless.Internal.d.d(jSONObject3.optString("PurposeId"))) {
                JSONObject jSONObject6 = new JSONObject();
                String strOptString = jSONObject3.optString("PurposeId");
                if (jSONObject3.optString("Status").contains("always")) {
                    str = "NO_CHOICE";
                } else if (new OTPublishersHeadlessSDK(this.a).getConsentStatusForGroupId(jSONObject3.optString("CustomGroupId"), jSONObject3.optString("Status")) == 0) {
                    str = "NOTGIVEN";
                } else {
                    str = "CONFIRMED";
                }
                if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString)) {
                    return;
                }
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject7 = jSONArray.getJSONObject(i2);
                    if (jSONObject7.has("Id") && strOptString.equalsIgnoreCase(jSONObject7.getString("Id"))) {
                        return;
                    }
                }
                if (C0167q.a(jSONObject3, this.h)) {
                    jSONObject6.put("Id", strOptString);
                    jSONObject6.put("TransactionType", str);
                    if (!jSONObject3.optString("Status").contains("always")) {
                        jSONObject2.put(jSONObject3.optString("PurposeId"), string);
                    }
                    jSONArray.put(jSONObject6);
                    jSONArray2.put(jSONObject6);
                }
            }
        }
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONArray jSONArray) throws JSONException {
        jSONObject.getJSONObject("consentPayload").put("purposes", jSONArray);
        jSONObject2.getJSONObject("consentPayload").put("purposes", jSONArray);
        SharedPreferences.Editor editorEdit = this.b.b().edit();
        editorEdit.putString("OTT_CONSENT_LOG_DATA", !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        editorEdit.putString("OT_CL_DEFAULT_PAYLOAD", !(jSONObject2 instanceof JSONObject) ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
        editorEdit.putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", !(jSONObject3 instanceof JSONObject) ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3));
        editorEdit.apply();
    }

    public final void a(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("culture")) {
                    C0166p.a(jSONObject.getJSONObject("culture"), this.a, this.c);
                }
            } catch (Exception e) {
                C0160j.a(e, new StringBuilder("error while parsing general vendors ott data "), 6, "OTData");
            }
        }
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        b("PcTextColor", jSONObject, jSONObject2);
        b("PcButtonColor", jSONObject, jSONObject2);
        b("PcButtonColor", jSONObject, jSONObject2);
        b("PcButtonTextColor", jSONObject, jSONObject2);
        b("PcBackgroundColor", jSONObject, jSONObject2);
        b("PcMenuColor", jSONObject, jSONObject2);
        b("PcMenuHighLightColor", jSONObject, jSONObject2);
        b("PcLinksTextColor", jSONObject, jSONObject2);
        b("OptanonLogo", jSONObject, jSONObject2);
        a("ShowCookieList", jSONObject, jSONObject2);
        a("PCShowCookieHost", jSONObject, jSONObject2);
        a("PCShowCookieDuration", jSONObject, jSONObject2);
        a("PCShowCookieType", jSONObject, jSONObject2);
        a("PCShowCookieCategory", jSONObject, jSONObject2);
        b("BConsentText", jSONObject, jSONObject2);
        b("BLegitInterestText", jSONObject, jSONObject2);
        if (jSONObject2.has("PCShowCookieDescription") && !jSONObject2.isNull("PCShowCookieDescription")) {
            jSONObject.put("PCShowCookieDescription", jSONObject2.get("PCShowCookieDescription").toString());
        }
        b("AllowHostOptOut", jSONObject, jSONObject2);
        b("IabLegalTextUrl", jSONObject, jSONObject2);
        jSONObject.put("BConsentPurposesText", jSONObject2.optString("BConsentPurposesText", ""));
        jSONObject.put("BLegitimateInterestPurposesText", jSONObject2.optString("BLegitimateInterestPurposesText", ""));
        jSONObject.put("BSpecialFeaturesText", jSONObject2.optString("BSpecialFeaturesText", ""));
        jSONObject.put("BSpecialPurposesText", jSONObject2.optString("BSpecialPurposesText", ""));
        jSONObject.put("BFeaturesText", jSONObject2.optString("BFeaturesText", ""));
    }

    public static void b(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getString(str));
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error in appending pc data key. key = ").append(str).append("Error message : "), 6, "OTData");
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:130:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:135:0x040d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0451  */
    /* JADX WARN: Code duplicated, block: B:167:0x052f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0648 A[PHI: r13 r19 r35
  0x0648: PHI (r13v40 java.lang.String) = (r13v37 java.lang.String), (r13v42 java.lang.String) binds: [B:210:0x0646, B:197:0x0615] A[DONT_GENERATE, DONT_INLINE]
  0x0648: PHI (r19v5 java.lang.String) = (r19v3 java.lang.String), (r19v6 java.lang.String) binds: [B:210:0x0646, B:197:0x0615] A[DONT_GENERATE, DONT_INLINE]
  0x0648: PHI (r35v8 java.lang.String) = (r35v6 java.lang.String), (r35v9 java.lang.String) binds: [B:210:0x0646, B:197:0x0615] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:215:0x0664  */
    /* JADX WARN: Code duplicated, block: B:220:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:270:0x0821  */
    /* JADX WARN: Code duplicated, block: B:271:0x0827  */
    /* JADX WARN: Code duplicated, block: B:274:0x083a  */
    /* JADX WARN: Code duplicated, block: B:277:0x0855  */
    /* JADX WARN: Code duplicated, block: B:286:0x087e  */
    /* JADX WARN: Code duplicated, block: B:371:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:61:0x0211  */
    public final boolean a(JSONObject jSONObject, boolean z) throws JSONException {
        boolean z2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        JSONArray jSONArray;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        boolean z3;
        int i;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        String str7;
        String str8;
        String str9;
        int i3;
        JSONObject jSONObject4;
        int i4;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
        JSONArray jSONArray2;
        String str10;
        JSONObject jSONObject5;
        JSONArray jSONArray3;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        String str11;
        String str12;
        boolean z4;
        String str13;
        String str14;
        SharedPreferences sharedPreferencesB = this.b.b();
        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
        String str15 = "culture";
        String str16 = "DomainData";
        if (!jSONObject.getJSONObject("culture").has("DomainData")) {
            return false;
        }
        boolean z5 = sharedPreferencesB.getBoolean("IS_IAB2_TEMPLATE", false);
        boolean z6 = sharedPreferencesB.getBoolean("IS_IAB2_V2_TEMPLATE", false);
        String strOptString = jSONObject.getJSONObject("culture").getJSONObject("DomainData").optString("IabType");
        if (C0167q.a(strOptString)) {
            boolean zE = com.onetrust.otpublishers.headless.Internal.d.e(strOptString);
            if (!zE) {
                str14 = "IabV2Data";
            } else {
                str14 = "Iab2V2Data";
            }
            boolean z7 = z && !com.onetrust.otpublishers.headless.Internal.d.d(jSONObject.getJSONObject("domain").getJSONObject(str14).getString("globalVendorListUrl"));
            editorEdit.putBoolean("IS_IAB2_TEMPLATE", true);
            if (zE) {
                if (z5 && !z6) {
                    a();
                    z5 = false;
                }
                editorEdit.putBoolean("IS_IAB2_V2_TEMPLATE", true);
                editorEdit.putBoolean("IS_IAB2_V0_TEMPLATE", false);
            } else {
                if (z5 && z6) {
                    a();
                    z5 = false;
                }
                editorEdit.putBoolean("IS_IAB2_V0_TEMPLATE", true);
                editorEdit.putBoolean("IS_IAB2_V2_TEMPLATE", false);
            }
            editorEdit.apply();
            z2 = z7;
        } else {
            editorEdit.putBoolean("IS_IAB2_TEMPLATE", false);
            editorEdit.putBoolean("IS_IAB2_V2_TEMPLATE", false);
            editorEdit.putBoolean("IS_IAB2_V0_TEMPLATE", false);
            editorEdit.apply();
            z2 = false;
        }
        JSONArray jSONArray4 = new JSONArray();
        JSONArray jSONArray5 = new JSONArray();
        JSONObject jSONObject8 = jSONObject.getJSONObject("culture").getJSONObject("DomainData");
        boolean z8 = (!jSONObject8.has("LegIntSettings") || jSONObject8.isNull("LegIntSettings")) ? false : jSONObject8.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
        String str17 = "Groups";
        String str18 = "IsIabPurpose";
        String str19 = "Status";
        String str20 = "CustomGroupId";
        if (!jSONObject8.has("Groups")) {
            str = "DomainData";
            str2 = "CustomGroupId";
            str3 = "Groups";
            str4 = "Status";
            str5 = "IsIabPurpose";
        } else {
            JSONArray jSONArray6 = jSONObject8.getJSONArray("Groups");
            if (jSONArray6.length() <= 0) {
                str = "DomainData";
                str2 = "CustomGroupId";
                str3 = "Groups";
                str4 = "Status";
                str5 = "IsIabPurpose";
            } else {
                this.c.a(jSONArray6);
                boolean z9 = z8;
                String string = this.b.b().getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", null);
                JSONArray jSONArray7 = jSONArray4;
                OTLogger.a("ContentValues", 3, "saved Purpose - Group map:" + string);
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                    jSONObject4 = new JSONObject(string);
                    this.e = true;
                } else {
                    jSONObject4 = new JSONObject();
                }
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = new OTPublishersHeadlessSDK(this.a);
                JSONObject jSONObject9 = new JSONObject();
                JSONObject jSONObject10 = new JSONObject();
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = oTPublishersHeadlessSDK2;
                JSONObject jSONObject11 = new JSONObject();
                JSONObject jSONObject12 = jSONObject4;
                JSONObject jSONObject13 = new JSONObject();
                JSONObject jSONObject14 = new JSONObject();
                JSONObject jSONObject15 = new JSONObject();
                JSONObject jSONObject16 = jSONObject10;
                this.f = new JSONArray();
                this.g = new JSONArray();
                int i5 = 0;
                while (i5 < jSONArray6.length()) {
                    JSONObject jSONObject17 = jSONObject12;
                    JSONObject jSONObject18 = new JSONObject();
                    JSONObject jSONObject19 = jSONObject17;
                    JSONObject jSONObject20 = jSONArray6.getJSONObject(i5);
                    boolean z10 = jSONObject20.getBoolean(str18);
                    String str21 = str17;
                    if (z10) {
                        OTPublishersHeadlessSDK oTPublishersHeadlessSDK4 = oTPublishersHeadlessSDK3;
                        i4 = i5;
                        oTPublishersHeadlessSDK = oTPublishersHeadlessSDK4;
                    } else {
                        int i6 = i5;
                        JSONArray jSONArray8 = jSONArray6;
                        if (jSONObject20.getString(str19).contains("always") || jSONObject20.getJSONArray("FirstPartyCookies").length() <= 0) {
                            oTPublishersHeadlessSDK = oTPublishersHeadlessSDK3;
                            i4 = i6;
                            jSONArray6 = jSONArray8;
                        } else {
                            str16 = str16;
                            str18 = str18;
                            jSONArray7 = jSONArray7;
                            oTPublishersHeadlessSDK = oTPublishersHeadlessSDK3;
                            jSONObject16 = jSONObject16;
                            jSONObject19 = jSONObject19;
                            i4 = i6;
                            jSONArray6 = jSONArray8;
                            a(jSONArray7, jSONArray6, jSONObject19, oTPublishersHeadlessSDK, i4, jSONObject18, jSONArray5);
                        }
                        JSONArray jSONArray9 = jSONArray5;
                        str15 = str15;
                        jSONObject7 = jSONObject19;
                        jSONArray3 = jSONArray9;
                        str20 = str20;
                        jSONObject5 = jSONObject18;
                        jSONObject6 = jSONObject15;
                        jSONArray2 = jSONArray6;
                        if (jSONObject20.getString(str19).contains("always")) {
                            str13 = str19;
                            if (jSONObject20.getJSONArray("FirstPartyCookies").length() <= 0 && !com.onetrust.otpublishers.headless.Internal.d.d(jSONObject20.optString("PurposeId"))) {
                                jSONObject5.put("Id", jSONObject20.optString("PurposeId"));
                                jSONObject5.put("TransactionType", "NO_CHOICE");
                                jSONArray7.put(jSONObject5);
                                JSONObject jSONObject21 = new JSONObject();
                                jSONObject21.put("Id", jSONObject20.optString("PurposeId"));
                                jSONObject21.put("TransactionType", "NO_CHOICE");
                                jSONArray3.put(jSONObject21);
                            }
                            if (!jSONObject20.getBoolean(str18) && jSONObject20.getBoolean("ShowInPopup") && C0167q.a(jSONObject20, this.h) && !com.onetrust.otpublishers.headless.Internal.d.d(jSONObject20.optString("PurposeId"))) {
                                jSONObject5.put("Id", jSONObject20.optString("PurposeId"));
                                jSONObject5.put("TransactionType", "NO_CHOICE");
                                jSONArray7.put(jSONObject5);
                                JSONObject jSONObject22 = new JSONObject();
                                jSONObject22.put("Id", jSONObject20.optString("PurposeId"));
                                jSONObject22.put("TransactionType", "NO_CHOICE");
                                jSONArray3.put(jSONObject22);
                            }
                        } else {
                            jSONObject11 = jSONObject11;
                            jSONObject7 = jSONObject7;
                            str13 = str19;
                        }
                        int i7 = i4 + 1;
                        oTPublishersHeadlessSDK3 = oTPublishersHeadlessSDK;
                        str20 = str20;
                        str15 = str15;
                        str19 = str13;
                        str17 = str21;
                        jSONObject15 = jSONObject6;
                        jSONArray6 = jSONArray2;
                        jSONObject12 = jSONObject7;
                        jSONArray7 = jSONArray7;
                        jSONArray5 = jSONArray3;
                        i5 = i7;
                        str18 = str18;
                        jSONObject11 = jSONObject11;
                        jSONObject16 = jSONObject16;
                        str16 = str16;
                    }
                    if (z10) {
                        JSONArray jSONArray10 = jSONArray7;
                        if (!C0167q.a(jSONObject20, this.h)) {
                            jSONArray2 = jSONArray6;
                            this.f.put(jSONObject20.optString("PurposeId"));
                            jSONObject7 = jSONObject19;
                            jSONArray3 = jSONArray5;
                            jSONObject5 = jSONObject18;
                            jSONArray7 = jSONArray10;
                        } else {
                            jSONArray2 = jSONArray6;
                            String strOptString2 = jSONObject20.optString("Type");
                            strOptString2.getClass();
                            strOptString2.hashCode();
                            switch (strOptString2) {
                                case "IAB2_PURPOSE":
                                case "IAB2V2_PURPOSE":
                                    str10 = "purposes";
                                    break;
                                case "IAB2V2_SPL_FEATURE":
                                case "IAB2_SPL_FEATURE":
                                    str10 = "special_feature_opt_ins";
                                    break;
                                case "IAB2V2_STACK":
                                case "IAB2_STACK":
                                    str10 = "stacks";
                                    break;
                                default:
                                    str10 = null;
                                    break;
                            }
                            JSONObject jSONObject23 = jSONObject19;
                            E e = new E(this.a);
                            if (com.onetrust.otpublishers.headless.Internal.d.d(str10) || !jSONObject20.has(str20)) {
                                str20 = str20;
                                jSONObject5 = jSONObject18;
                                jSONArray3 = jSONArray5;
                                jSONArray7 = jSONArray10;
                                str15 = str15;
                                jSONObject6 = jSONObject15;
                                jSONObject7 = jSONObject23;
                            } else {
                                String strB = E.b(jSONObject20.getString(str20));
                                boolean z11 = jSONObject20.getBoolean("ShowInPopup");
                                if (str10.equals("purposes") && z11) {
                                    if (jSONObject20.optBoolean("HasConsentOptOut", false)) {
                                        String str22 = str10;
                                        int iA = e.a(strB, str22, jSONObject20.getString(str19), this.b, true, jSONObject8);
                                        str12 = strB;
                                        str11 = str22;
                                        jSONObject9.put(str12, iA);
                                    } else {
                                        str11 = str10;
                                        str12 = strB;
                                    }
                                    jSONObject15.put(jSONObject20.getString(str20), str11);
                                    if (str12.equals(AdobeNotificationTrackingHelper.ACTION_OPENED)) {
                                        z4 = false;
                                        this.b.b().edit().putInt("OT_IAB_PURPOSEONETREATMENT", 0).apply();
                                    } else {
                                        z4 = false;
                                    }
                                    if (jSONObject20.optBoolean("HasLegIntOptOut", z4) && z9) {
                                        jSONObject14.put(str12, e.a(str12, "purposeLegitimateInterests", jSONObject20.optBoolean("HasLegIntOptOut", z4) ? "active" : "inactive", this.b, true, jSONObject8));
                                    }
                                    a(jSONArray10, jSONArray2, jSONObject23, oTPublishersHeadlessSDK, i4, jSONObject18, jSONArray5);
                                    jSONArray2 = jSONArray2;
                                    jSONObject23 = jSONObject23;
                                    JSONArray jSONArray11 = this.g;
                                    jSONArray10 = jSONArray10;
                                    if (!jSONObject20.optBoolean("HasConsentOptOut", false) && jSONObject20.has("PurposeId")) {
                                        jSONArray11.put(jSONObject20.getString("PurposeId"));
                                    }
                                    str20 = str20;
                                    jSONObject5 = jSONObject18;
                                    jSONArray3 = jSONArray5;
                                    jSONArray7 = jSONArray10;
                                    str15 = str15;
                                    jSONObject6 = jSONObject15;
                                    jSONObject7 = jSONObject23;
                                } else {
                                    String str23 = str10;
                                    if (str23.equals("special_feature_opt_ins") && z11) {
                                        jSONObject16.put(strB, e.a(strB, str23, jSONObject20.getString(str19), this.b, true, jSONObject8));
                                        jSONObject15.put(jSONObject20.getString(str20), str23);
                                        jSONArray7 = jSONArray10;
                                        a(jSONArray7, jSONArray2, jSONObject23, oTPublishersHeadlessSDK, i4, jSONObject18, jSONArray5);
                                        jSONObject7 = jSONObject23;
                                        jSONArray3 = jSONArray5;
                                        jSONObject5 = jSONObject18;
                                    } else {
                                        str20 = str20;
                                        jSONObject5 = jSONObject18;
                                        jSONArray3 = jSONArray5;
                                        jSONArray7 = jSONArray10;
                                        str15 = str15;
                                        jSONObject7 = jSONObject23;
                                        jSONObject6 = jSONObject15;
                                        if (str23.equals("stacks")) {
                                            jSONObject11.put(strB, e.a(strB, str23, jSONObject20.getString(str19), this.b, true, jSONObject8));
                                        }
                                    }
                                }
                            }
                        }
                        jSONObject6 = jSONObject15;
                    } else {
                        JSONArray jSONArray12 = jSONArray5;
                        str15 = str15;
                        jSONObject7 = jSONObject19;
                        jSONArray3 = jSONArray12;
                        str20 = str20;
                        jSONObject5 = jSONObject18;
                        jSONObject6 = jSONObject15;
                        jSONArray2 = jSONArray6;
                    }
                    if (jSONObject20.getString(str19).contains("always")) {
                        str13 = str19;
                        if (jSONObject20.getJSONArray("FirstPartyCookies").length() <= 0) {
                        }
                        if (!jSONObject20.getBoolean(str18)) {
                        }
                    } else {
                        jSONObject11 = jSONObject11;
                        jSONObject7 = jSONObject7;
                        str13 = str19;
                    }
                    int i8 = i4 + 1;
                    oTPublishersHeadlessSDK3 = oTPublishersHeadlessSDK;
                    str20 = str20;
                    str15 = str15;
                    str19 = str13;
                    str17 = str21;
                    jSONObject15 = jSONObject6;
                    jSONArray6 = jSONArray2;
                    jSONObject12 = jSONObject7;
                    jSONArray7 = jSONArray7;
                    jSONArray5 = jSONArray3;
                    i5 = i8;
                    str18 = str18;
                    jSONObject11 = jSONObject11;
                    jSONObject16 = jSONObject16;
                    str16 = str16;
                }
                str = str16;
                JSONObject jSONObject24 = jSONObject15;
                str3 = str17;
                str4 = str19;
                str5 = str18;
                jSONArray4 = jSONArray7;
                JSONObject jSONObject25 = jSONObject12;
                JSONArray jSONArray13 = jSONArray5;
                String str24 = str15;
                str2 = str20;
                jSONObject13.put("purposes", jSONObject9);
                jSONObject13.put("purposeLegitimateInterests", jSONObject14);
                jSONObject13.put("special_feature_opt_ins", jSONObject16);
                jSONObject13.put("stacks", jSONObject11);
                SharedPreferences.Editor editorEdit2 = this.b.b().edit();
                if (com.onetrust.otpublishers.headless.Internal.d.h(this.a)) {
                    editorEdit2.putString("OTT_IAB_CONSENTABLE_PURPOSES", !(jSONObject13 instanceof JSONObject) ? jSONObject13.toString() : JSONObjectInstrumentation.toString(jSONObject13));
                }
                editorEdit2.putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", !(jSONObject25 instanceof JSONObject) ? jSONObject25.toString() : JSONObjectInstrumentation.toString(jSONObject25));
                OTLogger.a("ContentValues", 3, "new Purpose - Group map : " + jSONObject25);
                editorEdit2.putString("OT_IAB_PURPOSE_TYPES", !(jSONObject24 instanceof JSONObject) ? jSONObject24.toString() : JSONObjectInstrumentation.toString(jSONObject24));
                editorEdit2.putString("OT_CL_DEFAULT_TRANSACTION_VALUES", !(jSONArray13 instanceof JSONArray) ? jSONArray13.toString() : JSONArrayInstrumentation.toString(jSONArray13));
                editorEdit2.apply();
                str15 = str24;
            }
        }
        String str25 = str;
        JSONObject jSONObject26 = jSONObject.getJSONObject(str15).getJSONObject(str25);
        String str26 = str3;
        if (jSONObject26.has(str26)) {
            JSONArray jSONArray14 = jSONObject26.getJSONArray(str26);
            if (jSONArray14.length() > 0) {
                String string2 = this.b.b().getString("OTT_CONSENT_STATUS", null);
                String string3 = this.b.b().getString("OTT_PARENT_GROUPS", null);
                JSONObject jSONObject27 = new JSONObject();
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                    jSONObject27 = new JSONObject(string3);
                }
                Iterator<String> itKeys = jSONObject27.keys();
                JSONArray jSONArray15 = new JSONArray();
                while (itKeys.hasNext()) {
                    jSONArray15.put(itKeys.next());
                }
                this.b.b().edit().putString("OTT_CONSENTABLE_PARENT_GROUPS", !(jSONArray15 instanceof JSONArray) ? jSONArray15.toString() : JSONArrayInstrumentation.toString(jSONArray15)).apply();
                if (!com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                    jSONObject2 = new JSONObject(string2);
                } else {
                    jSONObject2 = new JSONObject();
                }
                int i9 = 0;
                while (i9 < jSONArray14.length()) {
                    JSONObject jSONObject28 = jSONArray14.getJSONObject(i9);
                    JSONArray jSONArray16 = jSONArray4;
                    String str27 = str2;
                    if (jSONObject2.has(jSONObject28.optString(str27)) || jSONObject28.getBoolean(str5)) {
                        str7 = str15;
                        str8 = str25;
                        str9 = str4;
                    } else {
                        str8 = str25;
                        str9 = str4;
                        str7 = str15;
                        if (!jSONObject28.getString(str9).contains("always") && jSONObject28.getJSONArray("FirstPartyCookies").length() > 0) {
                            jSONObject2.put(jSONObject28.optString(str27), !jSONObject28.getString(str9).equals("inactive") ? 1 : 0);
                        }
                        i3 = 0;
                        while (i3 < jSONArray15.length()) {
                            if (!jSONArray15.getString(i3).equals(jSONArray14.getJSONObject(i9).optString(str27)) && !jSONObject2.has(jSONArray14.getJSONObject(i9).optString(str27))) {
                                jSONObject2.put(jSONArray15.getString(i3), !jSONArray14.getJSONObject(i9).getString(str9).equals("inactive") ? 1 : 0);
                            }
                            i3++;
                            str5 = str5;
                        }
                        i9++;
                        str4 = str9;
                        str2 = str27;
                        str15 = str7;
                        str25 = str8;
                        jSONArray4 = jSONArray16;
                    }
                    if (C0167q.a(jSONObject28, this.h) && !jSONObject2.has(jSONObject28.optString(str27)) && jSONObject28.optBoolean(str5, false) && jSONObject28.optBoolean("ShowInPopup", false) && jSONObject28.optBoolean("HasConsentOptOut", false)) {
                        jSONObject2.put(jSONObject28.optString(str27), !jSONObject28.getString(str9).equals("inactive") ? 1 : 0);
                    }
                    i3 = 0;
                    while (i3 < jSONArray15.length()) {
                        if (!jSONArray15.getString(i3).equals(jSONArray14.getJSONObject(i9).optString(str27))) {
                        }
                        i3++;
                        str5 = str5;
                    }
                    i9++;
                    str4 = str9;
                    str2 = str27;
                    str15 = str7;
                    str25 = str8;
                    jSONArray4 = jSONArray16;
                }
                String str28 = str15;
                str6 = str25;
                jSONArray = jSONArray4;
                if (new com.onetrust.otpublishers.headless.Internal.Models.d(this.a).a(jSONObject26)) {
                    this.i.getClass();
                    String strOptString3 = jSONObject26.optString("IabType");
                    if ("IAB2".equalsIgnoreCase(strOptString3) || "IAB2V2".equalsIgnoreCase(strOptString3)) {
                        a(jSONArray14, true, jSONObject2);
                    }
                }
                OTLogger.a("OTData", 3, "valid groups : " + jSONObject2);
                this.c.a.b().edit().putBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", a(jSONObject)).apply();
                if (this.c.o()) {
                    String string4 = this.b.b().getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", null);
                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string4)) {
                        jSONObject3 = new JSONObject(string4);
                    } else {
                        jSONObject3 = new JSONObject();
                    }
                    JSONArray jSONArray17 = new JSONArray();
                    if (jSONObject.has("profile")) {
                        JSONObject jSONObject29 = jSONObject.getJSONObject("profile");
                        if (jSONObject29.has("sync")) {
                            JSONObject jSONObject30 = jSONObject29.getJSONObject("sync");
                            if (jSONObject30.has("allPurposesUpdatedAfterSync")) {
                                String string5 = jSONObject30.getString("allPurposesUpdatedAfterSync");
                                C0154d.a("Storing allPurposesUpdatedAfterSync = ", 4, string5, "OTData");
                                this.b.b().edit().putString("OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC", string5).apply();
                                if (com.onetrust.otpublishers.headless.Internal.b.b(string5) && com.onetrust.otpublishers.headless.Internal.d.a(this.a) < 1) {
                                    com.onetrust.otpublishers.headless.Internal.d.a(2, this.a);
                                }
                            }
                            if (jSONObject30.has("eTag")) {
                                String string6 = jSONObject30.getString("eTag");
                                C0154d.a("Storing ETag = ", 4, string6, "OTData");
                                C0153c.a(this.b, "OT_ProfileSyncETag", string6);
                            }
                            if (jSONObject30.has("preferences")) {
                                jSONArray17 = jSONObject30.getJSONArray("preferences");
                            }
                        }
                    }
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray17)) {
                        z3 = false;
                    } else {
                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3 = this.b;
                        Context context = this.a;
                        int i10 = 0;
                        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                        boolean z12 = com.onetrust.otpublishers.headless.cmp.g.a;
                        if (z12) {
                            if (z12) {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sbA = C0152b.a("activeprofileId = ", string7, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                String strD2 = dVar2.d(string7);
                                if (strD2 == null) {
                                    strD2 = dVar2.d();
                                }
                                C0156f.a(sbA, strD2, context, 0, sharedPreferences);
                            } else {
                                i10 = 0;
                                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i10);
                                } else {
                                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i10);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string8 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                    strD = dVar.d(string8);
                                    if (strD == null) {
                                        strD = dVar.d();
                                    }
                                    C0156f.a(sb, strD, context, 0, sharedPreferences);
                                }
                            }
                        } else {
                            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", i10);
                            } else {
                                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", i10);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string9 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                strD = dVar.d(string9);
                                if (strD == null) {
                                    strD = dVar.d();
                                }
                                C0156f.a(sb2, strD, context, 0, sharedPreferences);
                            }
                        }
                        String string10 = eVar3.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                        if ((com.onetrust.otpublishers.headless.Internal.d.d(string10) ? 0L : Long.parseLong(string10)) == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                    for (int i11 = 0; i11 < jSONArray17.length(); i11++) {
                        JSONObject jSONObject31 = jSONArray17.getJSONObject(i11);
                        String string11 = jSONObject31.getString("id");
                        String string12 = jSONObject31.getString(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                        String string13 = jSONObject31.getString("updatedAfterSync");
                        if (com.onetrust.otpublishers.headless.Internal.d.d(string13) ? false : Boolean.parseBoolean(string13)) {
                            Locale locale = Locale.ENGLISH;
                            if (jSONObject3.has(string11.toUpperCase(locale))) {
                                String string14 = jSONObject3.getString(string11.toUpperCase(locale));
                                if (jSONObject2.has(string14)) {
                                    if ("OPT_OUT".equalsIgnoreCase(string12) || "PENDING".equalsIgnoreCase(string12) || "EXPIRED".equalsIgnoreCase(string12) || "WITHDRAWN".equalsIgnoreCase(string12)) {
                                        i2 = 0;
                                    } else {
                                        i2 = ConstantsKt.DEVICE_STATUS_ACTIVE.equalsIgnoreCase(string12) ? 1 : -1;
                                    }
                                    if (i2 != -1 && i2 != jSONObject2.getInt(string14)) {
                                        OTLogger.a("OTData", 4, "Status setting to " + i2 + ", groupID = " + string14 + ", purpose id = " + string11);
                                        jSONObject2.put(string14, i2);
                                        z3 = true;
                                    }
                                }
                            }
                        }
                    }
                    JSONObject jSONObject32 = new JSONObject();
                    if (jSONObject.has("profile")) {
                        JSONObject jSONObject33 = jSONObject.getJSONObject("profile");
                        if (jSONObject33.has("sync")) {
                            JSONObject jSONObject34 = jSONObject33.getJSONObject("sync");
                            if (jSONObject34.has("parentToggleState")) {
                                jSONObject32 = jSONObject34.getJSONObject("parentToggleState");
                            }
                        }
                    }
                    JSONArray jSONArrayNames = jSONObject32.names();
                    if (jSONArrayNames != null) {
                        for (int i12 = 0; i12 < jSONArrayNames.length(); i12++) {
                            String string15 = jSONArrayNames.getString(i12);
                            String string16 = jSONObject32.getString(string15);
                            if ("OPT_OUT".equalsIgnoreCase(string16) || "PENDING".equalsIgnoreCase(string16) || "EXPIRED".equalsIgnoreCase(string16) || "WITHDRAWN".equalsIgnoreCase(string16)) {
                                i = 0;
                            } else {
                                i = ConstantsKt.DEVICE_STATUS_ACTIVE.equalsIgnoreCase(string16) ? 1 : -1;
                            }
                            if (jSONObject2.has(string15)) {
                                if (i != -1 && i != jSONObject2.getInt(string15)) {
                                    OTLogger.a("OTData", 4, "Parent status setting to " + i + ", groupID = " + string15);
                                    jSONObject2.put(string15, i);
                                    z3 = true;
                                }
                            }
                        }
                    }
                    C0155e.a("saveSyncNotificationShowFlag: ", z3, 3, "ContentValues");
                    this.b.b().edit().putInt("OT_SHOW_SYNC_NOTIFICATION", z3 ? 12 : 10).apply();
                    try {
                        d(jSONObject);
                    } catch (Exception e2) {
                        C0160j.a(e2, new StringBuilder("UCP profile sync, error message = "), 6, "OTData");
                    }
                }
                try {
                    if (this.c.a.b().getInt("OT_MIGRATION_STATUS", 5) < 3) {
                        new H(this.a).a(jSONObject2);
                    }
                } catch (Exception e3) {
                    C0160j.a(e3, new StringBuilder("Migration Handler exception, error message = "), 6, "OTData");
                }
                C0157g.a(jSONObject2, this.b.b().edit(), "OTT_CONSENT_STATUS");
                str15 = str28;
            } else {
                str6 = str25;
                jSONArray = jSONArray4;
            }
        } else {
            str6 = str25;
            jSONArray = jSONArray4;
        }
        String str29 = str6;
        if (!jSONObject.getJSONObject(str15).getJSONObject(str29).optBoolean("IsConsentLoggingEnabled")) {
            OTLogger.a("OTData", 5, "Consent Logging not enabled");
            this.c.a.b().edit().putBoolean("OT_CONSENT_LOG_ENABLED", false).apply();
        } else {
            this.c.a.b().edit().putBoolean("OT_CONSENT_LOG_ENABLED", true).apply();
            try {
                if (z5 != this.b.b().getBoolean("IS_IAB2_TEMPLATE", false)) {
                    Context context2 = this.a;
                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER");
                    new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER");
                    eVar4.b().edit().putString("consentPayload", "").apply();
                    Context context3 = this.a;
                    com.onetrust.otpublishers.headless.Internal.Preferences.e eVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, "OTT_DEFAULT_USER");
                    new com.onetrust.otpublishers.headless.Internal.Preferences.e(context3, ".OT_CMP_DEFAULT_USER");
                    eVar5.b().edit().putString("OT_CL_DEFAULT_PAYLOAD", "").apply();
                }
                C0166p.a(jSONObject, jSONArray, this.a);
            } catch (Exception e4) {
                C0160j.a(e4, new StringBuilder("could not parse consent logging data. Error message = "), 6, "OTData");
            }
        }
        boolean z13 = this.h;
        try {
            if (jSONObject.getJSONObject(str15).has(str29) && jSONObject.getJSONObject(str15).getJSONObject(str29).has(str26)) {
                C0166p.a(jSONObject, z13);
            }
        } catch (JSONException e5) {
            C0159i.a(e5, new StringBuilder("error while formatting groups with err = "), 6, "AppDataParser");
        }
        editorEdit.putString("OTT_FORMATTED_DATA_TO_RETURN", !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        editorEdit.apply();
        return z2;
    }

    public static void a(JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, int i, JSONObject jSONObject2, JSONArray jSONArray3) throws JSONException {
        String strOptString;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(jSONArray2.getJSONObject(i).optString("PurposeId"))) {
            jSONObject2.put("Id", jSONArray2.getJSONObject(i).optString("PurposeId"));
            jSONObject2.put("TransactionType", oTPublishersHeadlessSDK.getConsentStatusForGroupId(jSONArray2.getJSONObject(i).optString("CustomGroupId"), jSONArray2.getJSONObject(i).getString("Status")) == 0 ? "NOTGIVEN" : "CONFIRMED");
            jSONArray.put(jSONObject2);
            strOptString = jSONArray2.getJSONObject(i).optString("PurposeId");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("Id", jSONArray2.getJSONObject(i).optString("PurposeId"));
            jSONObject3.put("TransactionType", jSONArray2.getJSONObject(i).getString("Status").equals("inactive") ? "NOTGIVEN" : "CONFIRMED");
            jSONArray3.put(jSONObject3);
        } else {
            strOptString = "OT_PURPOSE_ID_" + i;
        }
        jSONObject.put(strOptString, jSONArray2.getJSONObject(i).optString("CustomGroupId", ""));
    }

    public static boolean a(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("profile")) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("profile");
        if (!jSONObject2.has("sync")) {
            return false;
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("sync");
        if (jSONObject3.has("shouldShowBannerAsConsentExpired")) {
            return jSONObject3.getBoolean("shouldShowBannerAsConsentExpired");
        }
        return false;
    }

    public static boolean a(SharedPreferences sharedPreferences, JSONObject jSONObject, boolean z, JSONObject jSONObject2, String str) {
        if (str == null) {
            return z;
        }
        String strOptString = jSONObject2.optString(str.toLowerCase(Locale.ROOT));
        OTLogger.a("OTData", 3, "hasGrpConfigChanged: group type - " + strOptString + "group -" + str);
        if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString) || "BRANCH".equalsIgnoreCase(strOptString) || strOptString.equalsIgnoreCase("IAB2_STACK") || strOptString.equalsIgnoreCase("IAB2V2_STACK") || jSONObject.has(str) || z) {
            return z;
        }
        sharedPreferences.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", true).apply();
        return true;
    }

    public final void a(JSONArray jSONArray, JSONObject jSONObject, int i) throws JSONException {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
        boolean zEquals = jSONObject2.getString("Status").equals("inactive");
        int i2 = !zEquals ? 1 : 0;
        String strOptString = jSONObject2.optString("Parent");
        if (jSONObject2.getBoolean("IsIabPurpose") && jSONObject2.getBoolean("ShowInPopup") && C0167q.a(jSONObject2, this.h)) {
            jSONObject.put(jSONObject2.optString("CustomGroupId"), i2);
            boolean zB = this.c.b(strOptString);
            if (com.onetrust.otpublishers.headless.Internal.d.d(strOptString) || !zEquals || zB || strOptString.startsWith("IABV2") || strOptString.startsWith("IAB2V2") || strOptString.startsWith("ISFV2") || strOptString.startsWith("ISF2V2")) {
                return;
            }
            jSONObject.put(strOptString, i2);
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2.has("IsIabEnabled") && jSONObject2.has("IabType")) {
            jSONObject.put("IsIabEnabled", jSONObject2.getBoolean("IsIabEnabled"));
            jSONObject.put("IabType", jSONObject2.getString("IabType"));
            if (!jSONObject2.getBoolean("IsIabEnabled") || "".equals(jSONObject2.getString("IabType"))) {
                return;
            }
            b("BannerDPDTitle", jSONObject, jSONObject2);
            if (!jSONObject2.has("BannerDPDDescription") || jSONObject2.isNull("BannerDPDDescription")) {
                return;
            }
            jSONObject.put("BannerDPDDescription", jSONObject2.get("BannerDPDDescription").toString());
        }
    }

    public static void a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getBoolean(str));
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error in appending pc boolean data. key = ").append(str).append("Error message : "), 6, "OTData");
            }
        }
    }

    public final void b(JSONArray jSONArray, boolean z, JSONObject jSONObject) throws JSONException {
        for (int i = 0; i < jSONArray.length(); i++) {
            a(jSONArray, jSONObject, i);
        }
        if (z) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.b.b().edit();
        editorEdit.putString("OTT_CONSENT_STATUS", !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        String string = this.b.b().getString("OT_IAB_DEFAULT_AVL", "");
        if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            editorEdit.putString("OT_IAB_ACTIVE_VENDORLIST", string);
        }
        editorEdit.apply();
    }

    public final void a(JSONArray jSONArray, JSONArray jSONArray2, int i) throws JSONException {
        JSONObject jSONObject = jSONArray2.getJSONObject(i);
        if (!jSONObject.has("SubGroups")) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
            if (jSONObject2.getString("Type").equals("COOKIE") && jSONObject2.getString("Parent").isEmpty()) {
                if (jSONObject2.getJSONArray("FirstPartyCookies").length() > 0) {
                    jSONArray.put(jSONObject2);
                    return;
                }
                return;
            } else {
                if (jSONObject2.getBoolean("IsIabPurpose") && jSONObject2.getString("Parent").isEmpty() && jSONObject2.getBoolean("ShowInPopup") && C0167q.a(jSONObject2, this.h)) {
                    jSONArray.put(jSONObject2);
                    return;
                }
                return;
            }
        }
        if (jSONObject.getBoolean("ShowInPopup")) {
            jSONArray.put(jSONObject);
        }
    }

    public static JSONArray a(List list, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    com.onetrust.otpublishers.headless.UI.mobiledatautils.g.a(jSONArray, jSONArray2, i, new JSONObject());
                } catch (JSONException e) {
                    OTLogger.a("OTSDKListFilter", 6, "Error on parsing Categories list. Error msg = " + e.getMessage());
                }
            }
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                if (jSONArray2.getJSONObject(i2).has("CustomGroupId")) {
                    arrayList.add(jSONArray2.getJSONObject(i2).getString("CustomGroupId"));
                }
            }
        } catch (JSONException e2) {
            C0161k.a(e2, new StringBuilder("error while computing all categories e:"), 6, "OTData");
        }
        if (list.isEmpty()) {
            list = arrayList;
        }
        JSONArray jSONArray3 = new JSONArray();
        for (int i3 = 0; i3 < list.size(); i3++) {
            try {
                a(jSONArray, jSONArray3, ((String) list.get(i3)).trim());
            } catch (JSONException e3) {
                C0159i.a(e3, new StringBuilder("Error on parsing SDK list. Error msg = "), 6, "OTData");
            }
        }
        OTLogger.a("ContentValues", 3, "getSDKList Final: " + jSONArray3);
        return jSONArray3;
    }

    public static void a(JSONArray jSONArray, JSONArray jSONArray2, String str) throws JSONException {
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONArray jSONArray3 = jSONArray.getJSONObject(i).getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a.a("FirstPartyCookies", "firstPartyCookies"));
            String strOptString = jSONArray.getJSONObject(i).optString(com.onetrust.otpublishers.headless.cmp.g.a.a("CustomGroupId", "groupId"), "");
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (strOptString.equals(str)) {
                a(jSONArray2, jSONArray3);
                boolean zOptBoolean = jSONObject.optBoolean("ShowSubgroup");
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    zOptBoolean = jSONObject.has("children") && jSONObject.getJSONArray("children").length() > 0;
                }
                if (!jSONObject.has(com.onetrust.otpublishers.headless.cmp.g.a.a("SubGroups", "children")) || zOptBoolean) {
                    return;
                }
                int i2 = 0;
                while (true) {
                    Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("children", "cmpKeyName");
                    if (i2 >= jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a ? "children" : "SubGroups").length()) {
                        return;
                    }
                    Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("children", "cmpKeyName");
                    JSONObject jSONObject2 = jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a ? "children" : "SubGroups").getJSONObject(i2);
                    Intrinsics.checkNotNullParameter("FirstPartyCookies", "nonCMPKeyName");
                    Intrinsics.checkNotNullParameter("firstPartyCookies", "cmpKeyName");
                    a(jSONArray2, jSONObject2.getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a ? "firstPartyCookies" : "FirstPartyCookies"));
                    i2++;
                }
            } else {
                if (jSONObject.has(com.onetrust.otpublishers.headless.cmp.g.a.a("SubGroups", "children")) && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a.a("SubGroups", "children")))) {
                    int i3 = 0;
                    while (true) {
                        Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
                        Intrinsics.checkNotNullParameter("children", "cmpKeyName");
                        if (i3 < jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a ? "children" : "SubGroups").length()) {
                            Intrinsics.checkNotNullParameter("SubGroups", "nonCMPKeyName");
                            Intrinsics.checkNotNullParameter("children", "cmpKeyName");
                            JSONObject jSONObject3 = jSONObject.getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a ? "children" : "SubGroups").getJSONObject(i3);
                            Intrinsics.checkNotNullParameter("CustomGroupId", "nonCMPKeyName");
                            Intrinsics.checkNotNullParameter("groupId", "cmpKeyName");
                            if (str.equalsIgnoreCase(jSONObject3.optString(com.onetrust.otpublishers.headless.cmp.g.a ? "groupId" : "CustomGroupId", ""))) {
                                Intrinsics.checkNotNullParameter("FirstPartyCookies", "nonCMPKeyName");
                                Intrinsics.checkNotNullParameter("firstPartyCookies", "cmpKeyName");
                                a(jSONArray2, jSONObject3.getJSONArray(com.onetrust.otpublishers.headless.cmp.g.a ? "firstPartyCookies" : "FirstPartyCookies"));
                            }
                            i3++;
                        }
                    }
                }
            }
        }
    }

    public static void a(JSONArray jSONArray, JSONArray jSONArray2) throws JSONException {
        for (int i = 0; i < jSONArray2.length(); i++) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
            Intrinsics.checkNotNullParameter("Name", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("name", "cmpKeyName");
            jSONObject.put("Name", jSONObject2.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "name" : "Name"));
            JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
            Intrinsics.checkNotNullParameter("SdkId", "nonCMPKeyName");
            Intrinsics.checkNotNullParameter("sdkId", "cmpKeyName");
            jSONObject.put("SdkId", jSONObject3.getString(com.onetrust.otpublishers.headless.cmp.g.a ? "sdkId" : "SdkId"));
            JSONObject jSONObject4 = jSONArray2.getJSONObject(i);
            Intrinsics.checkNotNullParameter("Description", "nonCMPKeyName");
            String str = "description";
            Intrinsics.checkNotNullParameter("description", "cmpKeyName");
            if (!com.onetrust.otpublishers.headless.cmp.g.a) {
                str = "Description";
            }
            jSONObject.put("Description", jSONObject4.getString(str));
            jSONArray.put(jSONObject);
        }
    }

    public final void a(JSONArray jSONArray, boolean z, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(this.b.b().getString("OTT_CONSENT_STATUS", "{}"));
            if (!z) {
                a();
                jSONObject = jSONObject2;
            }
            if (jSONArray.length() > 0) {
                b(jSONArray, z, jSONObject);
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error while clearing IAB values on re-consent, err : "), 6, "OTData");
        }
        Context context = this.a;
        OTLogger.a("GoogleVendorHelper", 3, "Resetting user consent on Google vendor list.");
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER");
        String string = eVar.b().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", null);
        JSONObject jSONObject3 = new JSONObject();
        if (com.onetrust.otpublishers.headless.Internal.d.d(string)) {
            return;
        }
        try {
            jSONObject3 = new JSONObject(string);
        } catch (JSONException e2) {
            C0159i.a(e2, new StringBuilder("Error on parsing google vendors on clearUserConsent, error = "), 6, "GoogleVendorHelper");
        }
        D.a(context, eVar, new JSONObject(), jSONObject3);
    }

    public final void a() {
        String string;
        String string2 = this.b.b().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        if (com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string2);
            if (jSONObject.has("purposes")) {
                a("purposes", jSONObject);
            }
            if (jSONObject.has("purposeLegitimateInterests")) {
                a("purposeLegitimateInterests", jSONObject);
            }
            if (jSONObject.has("special_feature_opt_ins")) {
                a("special_feature_opt_ins", jSONObject);
            }
            SharedPreferences.Editor editorEdit = this.b.b().edit();
            if (jSONObject instanceof JSONObject) {
                string = JSONObjectInstrumentation.toString(jSONObject);
            } else {
                string = jSONObject.toString();
            }
            editorEdit.putString("OTT_IAB_CONSENTABLE_PURPOSES", string).apply();
            OTLogger.a("OTData", 3, "iab related values cleared on auto re-consent");
        } catch (JSONException e) {
            C0161k.a(e, new StringBuilder("Error when setting IAB default values on auto reconsent,"), 6, "OTData");
        }
    }

    public static void a(String str, JSONObject jSONObject) throws JSONException {
        boolean zEquals = str.equals("purposeLegitimateInterests");
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        JSONArray jSONArrayNames = jSONObject2.names();
        if (jSONArrayNames != null) {
            for (int i = 0; i < jSONObject2.length(); i++) {
                jSONObject2.put(jSONArrayNames.getString(i), zEquals ? 1 : 0);
            }
            jSONObject.put(str, jSONObject2);
        }
    }
}
