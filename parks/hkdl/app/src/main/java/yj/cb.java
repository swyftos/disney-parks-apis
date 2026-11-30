package yj;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nVerticalComposeScrollRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalComposeScrollRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeScrollRecorder\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,277:1\n215#2,2:278\n1#3:280\n1#3:291\n1603#4,9:281\n1855#4:290\n1856#4:292\n1612#4:293\n*S KotlinDebug\n*F\n+ 1 VerticalComposeScrollRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeScrollRecorder\n*L\n114#1:278,2\n248#1:291\n248#1:281,9\n248#1:290\n248#1:292\n248#1:293\n*E\n"})
public final class cb extends g2<k7.b> {
    public final y9 e;
    public final j2 f;
    public final gg g;
    public final vg h;
    public final v i;
    public final y6 j;
    public final oc k;
    public final aj.c l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(ln0.d0 d0Var, y9 y9Var, j2 j2Var, gg ggVar, vg vgVar, p3 p3Var, v vVar, y6 y6Var, oc ocVar) {
        super(d0Var, p3Var);
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(y9Var, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(j2Var, "treeTraverser");
        Intrinsics.checkNotNullParameter(ggVar, "viewBitmapProviderFactory");
        Intrinsics.checkNotNullParameter(vgVar, "callback");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        Intrinsics.checkNotNullParameter(vVar, "composeJsonViewProcessor");
        Intrinsics.checkNotNullParameter(y6Var, "screenWiseGraphHelper");
        Intrinsics.checkNotNullParameter(ocVar, "screenAppendStrategy");
        this.e = y9Var;
        this.f = j2Var;
        this.g = ggVar;
        this.h = vgVar;
        this.i = vVar;
        this.j = y6Var;
        this.k = ocVar;
        this.l = new aj.c("VerticalComposeScrollRecorder");
    }

    public static q8 l(ArrayList arrayList, k7.b bVar) {
        Intrinsics.checkNotNullParameter(arrayList, "androidComposeViewJsonList");
        Intrinsics.checkNotNullParameter(bVar, "context");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<q8> list = ((q8) it.next()).d;
            q8 q8Var = list != null ? list.get(0) : null;
            if (q8Var != null) {
                arrayList2.add(q8Var);
            }
        }
        return m(arrayList2, bVar.c.getContainerId());
    }

    public static q8 m(List list, String str) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q8 q8VarM = (q8) it.next();
            if (!Intrinsics.areEqual(q8VarM.a, str)) {
                q8VarM = m(q8VarM.d, str);
            }
            if (q8VarM != null) {
                return q8VarM;
            }
        }
        return null;
    }

    @Override // yj.g2
    public final aj.c a() {
        return this.l;
    }

    @Override // yj.g2
    public final void d(k7 k7Var) {
        k7.b bVar = (k7.b) k7Var;
        Intrinsics.checkNotNullParameter(bVar, "context");
        if (Intrinsics.areEqual(this.c, bVar.a)) {
            return;
        }
        this.d = null;
        this.c = bVar.a;
    }

    @Override // yj.g2
    public final boolean g(k7 k7Var) {
        k7.b bVar = (k7.b) k7Var;
        Intrinsics.checkNotNullParameter(bVar, "context");
        return bVar.b == 0;
    }

    @Override // yj.g2
    public final void j() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // yj.g2
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final Object f(k7.b bVar, ContinuationImpl continuationImpl) {
        qa qaVar;
        cb cbVar;
        ViewGroup viewGroup;
        sg sgVar;
        if (continuationImpl instanceof qa) {
            qaVar = (qa) continuationImpl;
            int i = qaVar.o;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                qaVar.o = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                qaVar = new qa(this, continuationImpl);
            }
        } else {
            qaVar = new qa(this, continuationImpl);
        }
        Object obj = qaVar.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = qaVar.o;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ViewGroup viewGroupE = e();
                if (viewGroupE != null) {
                    rh rhVar = new rh(new tk(), this.g.a);
                    qaVar.j = this;
                    qaVar.k = bVar;
                    qaVar.l = viewGroupE;
                    qaVar.o = 1;
                    Object objA = rhVar.a(qaVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cbVar = this;
                    viewGroup = viewGroupE;
                    obj = objA;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            viewGroup = qaVar.l;
            bVar = qaVar.k;
            cbVar = qaVar.j;
            ResultKt.throwOnFailure(obj);
            cbVar.n(viewGroup, cbVar.i(), bVar, sgVar);
            return Unit.INSTANCE;
        } finally {
            sgVar.a(viewGroup).recycle();
        }
        sgVar = (sg) obj;
    }

    public final void n(ViewGroup viewGroup, String str, k7.b bVar, sg sgVar) throws JSONException {
        Intrinsics.checkNotNullParameter(viewGroup, "root");
        Intrinsics.checkNotNullParameter(bVar, "context");
        Intrinsics.checkNotNullParameter(sgVar, "result");
        Bitmap bitmap = this.d;
        Intrinsics.checkNotNullParameter(viewGroup, "root");
        Intrinsics.checkNotNullParameter(bVar, "context");
        Intrinsics.checkNotNullParameter(sgVar, "result");
        Bitmap bitmapA = sgVar.a(viewGroup);
        if (bVar.c.getNumberOfPages() != 1) {
            bitmapA = this.k.a(bitmap, bitmapA, new l2(bVar.c.getScrollabeRect(), bVar.c.getInitialOffset(), bVar.c.getNumberOfPages(), bVar.b == 0, bVar.c.getNumberOfPages() == bVar.b + 1));
        }
        this.d = bitmapA;
        if (bVar.c.getNumberOfPages() == bVar.b + 1) {
            if (str == null) {
                throw new IllegalStateException("Screen url is null!");
            }
            Intrinsics.checkNotNullParameter(viewGroup, "root");
            Intrinsics.checkNotNullParameter(str, "screenUrl");
            Intrinsics.checkNotNullParameter(sgVar, "result");
            Intrinsics.checkNotNullParameter(bVar, "context");
            ArrayList arrayList = new ArrayList();
            u9 u9Var = new u9(arrayList);
            String strH = h();
            g gVarB = this.f.b(viewGroup, ((rm) this.b).f, this.e, sgVar, new a0(viewGroup, false), this.i, u9Var);
            gVarB.a = str;
            Intrinsics.checkNotNullParameter(strH, "<set-?>");
            gVarB.b = strH;
            q8 q8VarL = l(arrayList, bVar);
            y9 y9Var = this.e;
            y9Var.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(y9Var.f);
            for (Map.Entry<View, y9.b> entry : y9Var.g.entrySet()) {
                View key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                linkedHashMap.put(key, entry.getValue().a);
            }
            Intrinsics.checkNotNullParameter(gVarB, "screenGraph");
            Intrinsics.checkNotNullParameter(linkedHashMap, "externalJsonViewsMap");
            Bitmap bitmap2 = this.d;
            if (bitmap2 == null) {
                throw new IllegalStateException("Merged screenshot is null!");
            }
            rh.a aVar = new rh.a(bitmap2, true);
            Intrinsics.checkNotNullParameter(viewGroup, "root");
            Intrinsics.checkNotNullParameter(str, "screenUrl");
            Intrinsics.checkNotNullParameter(aVar, "resultFullScreen");
            Intrinsics.checkNotNullParameter(bVar, "context");
            ArrayList arrayList2 = new ArrayList();
            fa faVar = new fa(arrayList2);
            String strH2 = h();
            g gVarB2 = this.f.b(viewGroup, ((rm) this.b).f, this.e, aVar, new a0(viewGroup, false), this.i, faVar);
            gVarB2.a = str;
            Intrinsics.checkNotNullParameter(strH2, "<set-?>");
            gVarB2.b = strH2;
            q8 q8VarL2 = l(arrayList2, bVar);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                y9 y9Var2 = this.e;
                View view = (View) entry2.getKey();
                q8 q8Var = (q8) entry2.getValue();
                y9Var2.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(q8Var, "jsonView");
                if (view instanceof WebView) {
                    y9Var2.f.put((WebView) view, q8Var);
                } else {
                    com.contentsquare.android.api.bridge.flutter.a aVar2 = y9.h.get(view);
                    if (aVar2 != null) {
                        y9Var2.g.put(view, new y9.b(q8Var, aVar2));
                    }
                }
            }
            if (q8VarL == null) {
                o(gVarB, bitmap2);
                return;
            }
            if (this.d == null || q8VarL2 == null) {
                throw new IllegalStateException("Invalid snapshot");
            }
            y6 y6Var = this.j;
            l2 l2Var = new l2(bVar.c.getScrollabeRect(), bVar.c.getInitialOffset(), bVar.c.getNumberOfPages(), bVar.b == 0, bVar.c.getNumberOfPages() == bVar.b + 1);
            Rect rect = new Rect();
            viewGroup.getGlobalVisibleRect(rect);
            Unit unit = Unit.INSTANCE;
            y6Var.b(l2Var, rect, bitmap2, q8VarL2);
            q8VarL.d = q8VarL2.d;
            o(gVarB, bitmap2);
        }
    }

    public final void o(g gVar, Bitmap bitmap) {
        String strEncodeToString = "";
        if (this.e.d()) {
            rh.a aVar = new rh.a(bitmap, false);
            y9 y9Var = this.e;
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            if (bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "stream.toByteArray()");
                Intrinsics.checkNotNullParameter(byteArray, "imageByteArray");
                strEncodeToString = Base64.encodeToString(byteArray, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(imageByteArray, Base64.NO_WRAP)");
            }
            y9Var.c(gVar, strEncodeToString, aVar, this.h, this.a);
            return;
        }
        this.a.h(t1.g.a);
        vg vgVar = this.h;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray2, "stream.toByteArray()");
            Intrinsics.checkNotNullParameter(byteArray2, "imageByteArray");
            strEncodeToString = Base64.encodeToString(byteArray2, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(imageByteArray, Base64.NO_WRAP)");
        }
        vgVar.a(gVar, strEncodeToString, false);
    }
}
