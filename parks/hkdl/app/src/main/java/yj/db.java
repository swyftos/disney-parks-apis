package yj;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nAScreenChangedCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AScreenChangedCallback.kt\ncom/contentsquare/android/analytics/internal/features/screenview/AScreenChangedCallback\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,152:1\n26#2:153\n*S KotlinDebug\n*F\n+ 1 AScreenChangedCallback.kt\ncom/contentsquare/android/analytics/internal/features/screenview/AScreenChangedCallback\n*L\n20#1:153\n*E\n"})
public abstract class db {
    public static final ci.a[] e = new ci.a[0];
    public final bg a;
    public final aj.c b;
    public final p3 c;
    public boolean d;

    public db(bg bgVar, aj.c cVar, p3 p3Var) {
        Intrinsics.checkNotNullParameter(bgVar, "pathGenerator");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        this.a = bgVar;
        this.b = cVar;
        this.c = p3Var;
    }

    public abstract void a(int i, String str, String str2, ci.a[] aVarArr, boolean z, Long l, String str3);

    /* JADX WARN: Code duplicated, block: B:12:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x0054  */
    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x0054, please report this as an issue */
    public final void b(Activity activity, String str) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(str, "webViewUrl");
        String strA = this.a.a(activity, str);
        String str4 = ((rm) this.c).d;
        if (this.d) {
            if (str4 != null) {
                str2 = str4;
            }
            if (str2 == null) {
                return;
            }
            ci.a[] aVarArr = e;
            rm rmVar = (rm) this.c;
            rmVar.d = str2;
            rmVar.e = str;
            Intrinsics.checkNotNullParameter(aVarArr, "<set-?>");
            rmVar.f = aVarArr;
            a((int) Math.max(Math.min(1L, 2147483647L), -2147483648L), str, str2, aVarArr, false, null, str4);
            aj.c cVar = this.b;
            if (activity != null) {
                str3 = "[handleScreenChanged]: Was called for activity: [" + activity + ']';
            } else {
                str3 = "[handleScreenChanged]: Was called for WebView";
            }
            cVar.f(str3);
            this.d = false;
        }
        if (Intrinsics.areEqual(strA, str4)) {
            strA = null;
        }
        str2 = strA;
        if (str2 == null) {
            return;
        }
        ci.a[] aVarArr2 = e;
        rm rmVar2 = (rm) this.c;
        rmVar2.d = str2;
        rmVar2.e = str;
        Intrinsics.checkNotNullParameter(aVarArr2, "<set-?>");
        rmVar2.f = aVarArr2;
        a((int) Math.max(Math.min(1L, 2147483647L), -2147483648L), str, str2, aVarArr2, false, null, str4);
        aj.c cVar2 = this.b;
        if (activity != null) {
            str3 = "[handleScreenChanged]: Was called for activity: [" + activity + ']';
        } else {
            str3 = "[handleScreenChanged]: Was called for WebView";
        }
        cVar2.f(str3);
        this.d = false;
    }
}
