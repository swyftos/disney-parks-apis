package ak;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
@SourceDebugExtension({"SMAP\nEventStorageManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventStorageManager.kt\ncom/contentsquare/android/analytics/internal/features/events/storage/EventStorageManager\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,329:1\n11335#2:330\n11670#2,3:331\n*S KotlinDebug\n*F\n+ 1 EventStorageManager.kt\ncom/contentsquare/android/analytics/internal/features/events/storage/EventStorageManager\n*L\n251#1:330\n251#1:331,3\n*E\n"})
public final class k5 {

    @NotNull
    public final gj.h a;

    @NotNull
    public final ej.b b;

    @NotNull
    public final cj.c c;

    @NotNull
    public final String d;
    public String e;
    public int f;
    public int g;
    public int h;

    public k5(@NotNull Context context, @NotNull ej.b bVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "session");
        gj.h hVar = new gj.h();
        String absolutePath = context.getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "context.filesDir.absolutePath");
        Intrinsics.checkNotNullParameter(hVar, "storageUtil");
        Intrinsics.checkNotNullParameter(absolutePath, "appFilesLocation");
        Intrinsics.checkNotNullParameter(bVar, "session");
        this.a = hVar;
        this.b = bVar;
        this.c = new cj.c("EventStorageManager");
        this.d = absolutePath + File.separator + "cs";
        this.g = -1;
        h();
    }

    public final int a(int i) {
        Integer numValueOf;
        int i2;
        int i3;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d);
        String str = File.separator;
        sb.append(str);
        sb.append("evts");
        sb.append(str);
        sb.append(i);
        String[] strArrN = this.a.n(sb.toString());
        if (strArrN == null || strArrN.length == 0) {
            numValueOf = null;
        } else {
            try {
                i2 = Integer.parseInt(strArrN[0]);
            } catch (NumberFormatException e) {
                wd.a(this.c, "[initBucketNumberAndSize] trying to convert the bucket to an integer but failed", e);
                i2 = 0;
            }
            numValueOf = Integer.valueOf(i2);
            IntIterator it = new IntRange(1, ArraysKt.getLastIndex(strArrN)).iterator();
            while (it.hasNext()) {
                try {
                    i3 = Integer.parseInt(strArrN[it.nextInt()]);
                } catch (NumberFormatException e2) {
                    wd.a(this.c, "[initBucketNumberAndSize] trying to convert the bucket to an integer but failed", e2);
                    i3 = 0;
                }
                Integer numValueOf2 = Integer.valueOf(i3);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final List<Integer> b(String str) {
        int i;
        String[] strArrN = this.a.n(str);
        if (strArrN == null) {
            this.c.l("error while listing folder, returning an empty array.");
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(strArrN.length);
        for (String str2 : strArrN) {
            try {
                i = Integer.parseInt(str2);
            } catch (NumberFormatException e) {
                wd.a(this.c, "Failed to parse the file name to integer", e);
                i = -1;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public final synchronized void c() {
        this.f++;
        this.h = 0;
        gj.h hVar = this.a;
        String str = this.e;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionStoragePath");
            str = null;
        }
        hVar.o(str);
        int i = this.g;
        int i2 = this.f;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.d);
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("evts");
        sb2.append(str2);
        sb2.append(i);
        sb.append(sb2.toString());
        sb.append(str2);
        sb.append(i2);
        this.a.r(new File(sb.toString()));
    }

    public final synchronized void d(int i, int i2) {
        try {
            gj.h hVar = this.a;
            StringBuilder sb = new StringBuilder();
            sb.append(this.d);
            String str = File.separator;
            sb.append(str);
            sb.append("evts");
            sb.append(str);
            sb.append(i);
            sb.append(str);
            sb.append(i2);
            if (!hVar.b(sb.toString())) {
                this.c.h("failed to delete file for session " + i + ", bucket " + i2);
            }
            String str2 = this.d + str + "evts" + str + i;
            String[] strArrN = this.a.n(str2);
            if (strArrN == null || strArrN.length == 0) {
                this.a.b(str2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void e(JSONObject jSONObject, int i, int i2) {
        String userId;
        try {
            String string = jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(string, "event.toString()");
            String strReplace$default = StringsKt.replace$default(string, "\n", ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null);
            this.c.f("Storing json to Session " + i + ", bucket " + i2 + ": " + strReplace$default);
            gj.h hVar = this.a;
            StringBuilder sb = new StringBuilder();
            sb.append(this.d);
            String str = File.separator;
            sb.append(str);
            sb.append("evts");
            sb.append(str);
            sb.append(i);
            hVar.o(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.d + str + "evts" + str + i);
            sb2.append(str);
            sb2.append(i2);
            String string2 = sb2.toString();
            File fileE = this.a.e(string2);
            if ((!fileE.exists() || fileE.length() == 0) && (userId = this.b.getUserId()) != null) {
                strReplace$default = "cs_user_id:" + userId + '\n' + strReplace$default;
            }
            this.a.t(string2, strReplace$default + '\n', true);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @NotNull
    public final synchronized Pair<String, List<JSONObject>> f(int i, int i2) {
        String str;
        ArrayList arrayList;
        this.c.f("Retrieving bucket content for session " + i + " bucket " + i2);
        StringBuilder sb = new StringBuilder();
        sb.append(this.d);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("evts");
        sb.append(str2);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        Pair<String, List<String>> pairG = g(sb.toString());
        str = (String) pairG.component1();
        List list = (List) pairG.component2();
        arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = StringsKt.trim((String) it.next()).toString();
            if (string.length() > 0) {
                try {
                    arrayList.add(new JSONObject(string));
                } catch (JSONException e) {
                    wd.a(this.c, "!! DATALOSS !! Failed to serialize string to JSON Object", e);
                }
            }
        }
        return new Pair<>(str, arrayList);
    }

    public final Pair<String, List<String>> g(String str) {
        List mutableList = CollectionsKt.toMutableList(this.a.q(str));
        String strSubstring = null;
        if (!mutableList.isEmpty()) {
            String str2 = (String) mutableList.get(0);
            if (StringsKt.startsWith$default(str2, "cs_user_id:", false, 2, (Object) null)) {
                strSubstring = str2.substring(11);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                mutableList.remove(0);
            }
        }
        return new Pair<>(strSubstring, mutableList);
    }

    public final void h() {
        int size;
        int sessionId = this.b.getSessionId();
        if (this.g != sessionId) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.d);
            String str = File.separator;
            sb.append(str);
            sb.append("evts");
            sb.append(str);
            sb.append(sessionId);
            String string = sb.toString();
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            this.e = string;
            this.g = sessionId;
            int iA = a(sessionId);
            this.f = iA;
            if (iA == 0) {
                size = 0;
            } else {
                int i = this.g;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.d + str + "evts" + str + i);
                sb2.append(str);
                sb2.append(iA);
                size = ((List) g(sb2.toString()).getSecond()).size();
            }
            this.h = size;
        }
    }
}
