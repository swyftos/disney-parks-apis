package D6;

import K4.AbstractC0947f;
import K4.AbstractC0950i;
import K4.C0949h;
import W4.C2005m;
import W4.InterfaceC1998f;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final AbstractC0950i f1566A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final AbstractC0950i f1567B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.d[] f1568a = new com.google.android.gms.common.d[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1578k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1579l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1580m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1581n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1584q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1585r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1586s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1587t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1588u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1589v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1590w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1591x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1592y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final com.google.android.gms.common.d f1593z;

    static {
        com.google.android.gms.common.d dVar = new com.google.android.gms.common.d("vision.barcode", 1L);
        f1569b = dVar;
        com.google.android.gms.common.d dVar2 = new com.google.android.gms.common.d("vision.custom.ica", 1L);
        f1570c = dVar2;
        com.google.android.gms.common.d dVar3 = new com.google.android.gms.common.d("vision.face", 1L);
        f1571d = dVar3;
        com.google.android.gms.common.d dVar4 = new com.google.android.gms.common.d("vision.ica", 1L);
        f1572e = dVar4;
        com.google.android.gms.common.d dVar5 = new com.google.android.gms.common.d("vision.ocr", 1L);
        f1573f = dVar5;
        f1574g = new com.google.android.gms.common.d("mlkit.ocr.chinese", 1L);
        f1575h = new com.google.android.gms.common.d("mlkit.ocr.common", 1L);
        f1576i = new com.google.android.gms.common.d("mlkit.ocr.devanagari", 1L);
        f1577j = new com.google.android.gms.common.d("mlkit.ocr.japanese", 1L);
        f1578k = new com.google.android.gms.common.d("mlkit.ocr.korean", 1L);
        com.google.android.gms.common.d dVar6 = new com.google.android.gms.common.d("mlkit.langid", 1L);
        f1579l = dVar6;
        com.google.android.gms.common.d dVar7 = new com.google.android.gms.common.d("mlkit.nlclassifier", 1L);
        f1580m = dVar7;
        com.google.android.gms.common.d dVar8 = new com.google.android.gms.common.d("tflite_dynamite", 1L);
        f1581n = dVar8;
        com.google.android.gms.common.d dVar9 = new com.google.android.gms.common.d("mlkit.barcode.ui", 1L);
        f1582o = dVar9;
        com.google.android.gms.common.d dVar10 = new com.google.android.gms.common.d("mlkit.smartreply", 1L);
        f1583p = dVar10;
        f1584q = new com.google.android.gms.common.d("mlkit.image.caption", 1L);
        f1585r = new com.google.android.gms.common.d("mlkit.docscan.detect", 1L);
        f1586s = new com.google.android.gms.common.d("mlkit.docscan.crop", 1L);
        f1587t = new com.google.android.gms.common.d("mlkit.docscan.enhance", 1L);
        f1588u = new com.google.android.gms.common.d("mlkit.docscan.ui", 1L);
        f1589v = new com.google.android.gms.common.d("mlkit.docscan.stain", 1L);
        f1590w = new com.google.android.gms.common.d("mlkit.docscan.shadow", 1L);
        f1591x = new com.google.android.gms.common.d("mlkit.quality.aesthetic", 1L);
        f1592y = new com.google.android.gms.common.d("mlkit.quality.technical", 1L);
        f1593z = new com.google.android.gms.common.d("mlkit.segmentation.subject", 1L);
        C0949h c0949h = new C0949h();
        c0949h.a("barcode", dVar);
        c0949h.a("custom_ica", dVar2);
        c0949h.a("face", dVar3);
        c0949h.a("ica", dVar4);
        c0949h.a("ocr", dVar5);
        c0949h.a("langid", dVar6);
        c0949h.a("nlclassifier", dVar7);
        c0949h.a("tflite_dynamite", dVar8);
        c0949h.a("barcode_ui", dVar9);
        c0949h.a("smart_reply", dVar10);
        f1566A = c0949h.b();
        C0949h c0949h2 = new C0949h();
        c0949h2.a("com.google.android.gms.vision.barcode", dVar);
        c0949h2.a("com.google.android.gms.vision.custom.ica", dVar2);
        c0949h2.a("com.google.android.gms.vision.face", dVar3);
        c0949h2.a("com.google.android.gms.vision.ica", dVar4);
        c0949h2.a("com.google.android.gms.vision.ocr", dVar5);
        c0949h2.a("com.google.android.gms.mlkit.langid", dVar6);
        c0949h2.a("com.google.android.gms.mlkit.nlclassifier", dVar7);
        c0949h2.a("com.google.android.gms.tflite_dynamite", dVar8);
        c0949h2.a("com.google.android.gms.mlkit_smartreply", dVar10);
        f1567B = c0949h2.b();
    }

    @Deprecated
    public static boolean a(Context context, List<String> list) throws Throwable {
        if (com.google.android.gms.common.e.f().a(context) >= 221500000) {
            return b(context, f(f1567B, list));
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                DynamiteModule.e(context, DynamiteModule.f26854b, it.next());
            }
            return true;
        } catch (DynamiteModule.LoadingException unused) {
            return false;
        }
    }

    public static boolean b(Context context, final com.google.android.gms.common.d[] dVarArr) {
        try {
            return ((p318y4.b) C2005m.a(p318y4.c.a(context).d(new p292w4.b() { // from class: D6.D
                @Override // p292w4.b
                public final com.google.android.gms.common.d[] a() {
                    com.google.android.gms.common.d[] dVarArr2 = m.f1568a;
                    return dVarArr;
                }
            }).d(new InterfaceC1998f() { // from class: D6.E
                @Override // W4.InterfaceC1998f
                public final void b(Exception exc) {
                    Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            }))).h();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e10);
            return false;
        }
    }

    @Deprecated
    public static void c(Context context, String str) {
        d(context, AbstractC0947f.k(str));
    }

    @Deprecated
    public static void d(Context context, List<String> list) {
        if (com.google.android.gms.common.e.f().a(context) >= 221500000) {
            e(context, f(f1566A, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void e(Context context, final com.google.android.gms.common.d[] dVarArr) {
        p318y4.c.a(context).h(p318y4.f.d().a(new p292w4.b() { // from class: D6.B
            @Override // p292w4.b
            public final com.google.android.gms.common.d[] a() {
                com.google.android.gms.common.d[] dVarArr2 = m.f1568a;
                return dVarArr;
            }
        }).b()).d(new InterfaceC1998f() { // from class: D6.C
            @Override // W4.InterfaceC1998f
            public final void b(Exception exc) {
                Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }

    private static com.google.android.gms.common.d[] f(Map map, List list) {
        com.google.android.gms.common.d[] dVarArr = new com.google.android.gms.common.d[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            dVarArr[i10] = (com.google.android.gms.common.d) C2608m.l((com.google.android.gms.common.d) map.get(list.get(i10)));
        }
        return dVarArr;
    }
}
