package H6;

import L4.AbstractC0197f;
import L4.AbstractC0200i;
import L4.C0199h;
import X4.C0769m;
import X4.InterfaceC0762f;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class m {
    private static final AbstractC0200i A;
    private static final AbstractC0200i B;
    public static final com.google.android.gms.common.d[] a = new com.google.android.gms.common.d[0];
    public static final com.google.android.gms.common.d b;
    public static final com.google.android.gms.common.d c;
    public static final com.google.android.gms.common.d d;
    public static final com.google.android.gms.common.d e;
    public static final com.google.android.gms.common.d f;
    public static final com.google.android.gms.common.d g;
    public static final com.google.android.gms.common.d h;
    public static final com.google.android.gms.common.d i;
    public static final com.google.android.gms.common.d j;
    public static final com.google.android.gms.common.d k;
    public static final com.google.android.gms.common.d l;
    public static final com.google.android.gms.common.d m;
    public static final com.google.android.gms.common.d n;
    public static final com.google.android.gms.common.d o;
    public static final com.google.android.gms.common.d p;
    public static final com.google.android.gms.common.d q;
    public static final com.google.android.gms.common.d r;
    public static final com.google.android.gms.common.d s;
    public static final com.google.android.gms.common.d t;
    public static final com.google.android.gms.common.d u;
    public static final com.google.android.gms.common.d v;
    public static final com.google.android.gms.common.d w;
    public static final com.google.android.gms.common.d x;
    public static final com.google.android.gms.common.d y;
    public static final com.google.android.gms.common.d z;

    static {
        com.google.android.gms.common.d dVar = new com.google.android.gms.common.d("vision.barcode", 1L);
        b = dVar;
        com.google.android.gms.common.d dVar2 = new com.google.android.gms.common.d("vision.custom.ica", 1L);
        c = dVar2;
        com.google.android.gms.common.d dVar3 = new com.google.android.gms.common.d("vision.face", 1L);
        d = dVar3;
        com.google.android.gms.common.d dVar4 = new com.google.android.gms.common.d("vision.ica", 1L);
        e = dVar4;
        com.google.android.gms.common.d dVar5 = new com.google.android.gms.common.d("vision.ocr", 1L);
        f = dVar5;
        g = new com.google.android.gms.common.d("mlkit.ocr.chinese", 1L);
        h = new com.google.android.gms.common.d("mlkit.ocr.common", 1L);
        i = new com.google.android.gms.common.d("mlkit.ocr.devanagari", 1L);
        j = new com.google.android.gms.common.d("mlkit.ocr.japanese", 1L);
        k = new com.google.android.gms.common.d("mlkit.ocr.korean", 1L);
        com.google.android.gms.common.d dVar6 = new com.google.android.gms.common.d("mlkit.langid", 1L);
        l = dVar6;
        com.google.android.gms.common.d dVar7 = new com.google.android.gms.common.d("mlkit.nlclassifier", 1L);
        m = dVar7;
        com.google.android.gms.common.d dVar8 = new com.google.android.gms.common.d("tflite_dynamite", 1L);
        n = dVar8;
        com.google.android.gms.common.d dVar9 = new com.google.android.gms.common.d("mlkit.barcode.ui", 1L);
        o = dVar9;
        com.google.android.gms.common.d dVar10 = new com.google.android.gms.common.d("mlkit.smartreply", 1L);
        p = dVar10;
        q = new com.google.android.gms.common.d("mlkit.image.caption", 1L);
        r = new com.google.android.gms.common.d("mlkit.docscan.detect", 1L);
        s = new com.google.android.gms.common.d("mlkit.docscan.crop", 1L);
        t = new com.google.android.gms.common.d("mlkit.docscan.enhance", 1L);
        u = new com.google.android.gms.common.d("mlkit.docscan.ui", 1L);
        v = new com.google.android.gms.common.d("mlkit.docscan.stain", 1L);
        w = new com.google.android.gms.common.d("mlkit.docscan.shadow", 1L);
        x = new com.google.android.gms.common.d("mlkit.quality.aesthetic", 1L);
        y = new com.google.android.gms.common.d("mlkit.quality.technical", 1L);
        z = new com.google.android.gms.common.d("mlkit.segmentation.subject", 1L);
        C0199h c0199h = new C0199h();
        c0199h.a("barcode", dVar);
        c0199h.a("custom_ica", dVar2);
        c0199h.a("face", dVar3);
        c0199h.a("ica", dVar4);
        c0199h.a("ocr", dVar5);
        c0199h.a("langid", dVar6);
        c0199h.a("nlclassifier", dVar7);
        c0199h.a("tflite_dynamite", dVar8);
        c0199h.a("barcode_ui", dVar9);
        c0199h.a("smart_reply", dVar10);
        A = c0199h.b();
        C0199h c0199h2 = new C0199h();
        c0199h2.a("com.google.android.gms.vision.barcode", dVar);
        c0199h2.a("com.google.android.gms.vision.custom.ica", dVar2);
        c0199h2.a("com.google.android.gms.vision.face", dVar3);
        c0199h2.a("com.google.android.gms.vision.ica", dVar4);
        c0199h2.a("com.google.android.gms.vision.ocr", dVar5);
        c0199h2.a("com.google.android.gms.mlkit.langid", dVar6);
        c0199h2.a("com.google.android.gms.mlkit.nlclassifier", dVar7);
        c0199h2.a("com.google.android.gms.tflite_dynamite", dVar8);
        c0199h2.a("com.google.android.gms.mlkit_smartreply", dVar10);
        B = c0199h2.b();
    }

    @Deprecated
    public static boolean a(Context context, List<String> list) throws Throwable {
        if (com.google.android.gms.common.e.f().a(context) >= 221500000) {
            return b(context, f(B, list));
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                DynamiteModule.e(context, DynamiteModule.b, it.next());
            }
            return true;
        } catch (DynamiteModule.LoadingException unused) {
            return false;
        }
    }

    public static boolean b(Context context, final com.google.android.gms.common.d[] dVarArr) {
        try {
            return ((p078z4.b) C0769m.a(p078z4.c.a(context).b(new p070x4.b() { // from class: H6.D
                @Override // p070x4.b
                public final com.google.android.gms.common.d[] a() {
                    com.google.android.gms.common.d[] dVarArr2 = m.a;
                    return dVarArr;
                }
            }).d(new InterfaceC0762f() { // from class: H6.E
                @Override // X4.InterfaceC0762f
                public final void b(Exception exc) {
                    Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            }))).h();
        } catch (InterruptedException | ExecutionException e2) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e2);
            return false;
        }
    }

    @Deprecated
    public static void c(Context context, String str) {
        d(context, AbstractC0197f.k(str));
    }

    @Deprecated
    public static void d(Context context, List<String> list) {
        if (com.google.android.gms.common.e.f().a(context) >= 221500000) {
            e(context, f(A, list));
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
        p078z4.c.a(context).f(p078z4.f.d().a(new p070x4.b() { // from class: H6.B
            @Override // p070x4.b
            public final com.google.android.gms.common.d[] a() {
                com.google.android.gms.common.d[] dVarArr2 = m.a;
                return dVarArr;
            }
        }).b()).d(new InterfaceC0762f() { // from class: H6.C
            @Override // X4.InterfaceC0762f
            public final void b(Exception exc) {
                Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }

    private static com.google.android.gms.common.d[] f(Map map, List list) {
        com.google.android.gms.common.d[] dVarArr = new com.google.android.gms.common.d[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            dVarArr[i2] = (com.google.android.gms.common.d) C0819m.l((com.google.android.gms.common.d) map.get(list.get(i2)));
        }
        return dVarArr;
    }
}
