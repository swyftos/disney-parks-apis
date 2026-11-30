package yj;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nVerticalRecyclerViewScreenRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalRecyclerViewScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalRecyclerViewScreenRecorder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,276:1\n1#2:277\n1#2:293\n1#2:299\n1549#3:278\n1620#3,3:279\n1360#3:282\n1446#3,5:283\n1549#3:288\n1620#3,3:289\n2634#3:292\n1549#3:294\n1620#3,3:295\n2634#3:298\n*S KotlinDebug\n*F\n+ 1 VerticalRecyclerViewScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalRecyclerViewScreenRecorder\n*L\n245#1:293\n247#1:299\n178#1:278\n178#1:279,3\n226#1:282\n226#1:283,5\n238#1:288\n238#1:289,3\n245#1:292\n247#1:294\n247#1:295,3\n247#1:298\n*E\n"})
public final class ed extends g2<k7.d> {
    public final y9 e;
    public final j2 f;
    public final gg g;
    public final vg h;
    public final v i;
    public final v0 j;
    public final jj k;
    public final aj.c l;
    public g m;
    public q8 n;

    public static final class a extends Lambda implements Function2<View, q8, Unit> {
        public final /* synthetic */ View a;
        public final /* synthetic */ ed b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, ed edVar) {
            super(2);
            this.a = view;
            this.b = edVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            View view = (View) obj;
            q8 q8Var = (q8) obj2;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(q8Var, "jsonView");
            if (Intrinsics.areEqual(view, this.a)) {
                this.b.n = q8Var;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(ln0.d0 d0Var, y9 y9Var, j2 j2Var, gg ggVar, vg vgVar, p3 p3Var, v vVar, v0 v0Var, jj jjVar) {
        super(d0Var, p3Var);
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(y9Var, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(j2Var, "treeTraverser");
        Intrinsics.checkNotNullParameter(ggVar, "viewBitmapProviderFactory");
        Intrinsics.checkNotNullParameter(vgVar, "callback");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        Intrinsics.checkNotNullParameter(vVar, "composeScreenGraphGenerator");
        Intrinsics.checkNotNullParameter(v0Var, "previewBitmapBuilder");
        Intrinsics.checkNotNullParameter(jjVar, "mergedScreenshotsBitmapBuilder");
        this.e = y9Var;
        this.f = j2Var;
        this.g = ggVar;
        this.h = vgVar;
        this.i = vVar;
        this.j = v0Var;
        this.k = jjVar;
        this.l = new aj.c("VerticalRecyclerViewScreenRecorder");
    }

    public static ArrayList l(q8 q8Var) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(q8Var, "view");
        ArrayList arrayList = new ArrayList();
        arrayList.add(q8Var);
        List<q8> list = q8Var.d;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(l((q8) it.next()));
            }
            listEmptyList = CollectionsKt.flatten(arrayList2);
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        arrayList.addAll(listEmptyList);
        return arrayList;
    }

    @Override // yj.g2
    public final aj.c a() {
        return this.l;
    }

    @Override // yj.g2
    public final void d(k7 k7Var) {
        k7.d dVar = (k7.d) k7Var;
        Intrinsics.checkNotNullParameter(dVar, "context");
        if (Intrinsics.areEqual(this.c, dVar.a)) {
            return;
        }
        this.c = null;
        this.d = null;
        this.m = null;
        this.n = null;
        v0 v0Var = this.j;
        v0Var.c = null;
        v0Var.d = 0;
        v0Var.a = 0;
        v0Var.b = 0;
        jj jjVar = this.k;
        jjVar.a = null;
        jjVar.b = 0;
        jjVar.c = 0;
        jjVar.d = 0;
        this.c = dVar.a;
    }

    @Override // yj.g2
    public final boolean g(k7 k7Var) {
        k7.d dVar = (k7.d) k7Var;
        Intrinsics.checkNotNullParameter(dVar, "context");
        return dVar.e.contains(0);
    }

    @Override // yj.g2
    public final void j() {
        ViewGroup viewGroupE = e();
        if (viewGroupE != null) {
            v0 v0Var = this.j;
            int width = viewGroupE.getWidth();
            int height = viewGroupE.getHeight();
            v0Var.a = width;
            v0Var.b = height;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // yj.g2
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final Object f(k7.d dVar, ContinuationImpl continuationImpl) {
        qd qdVar;
        ed edVar;
        ViewGroup viewGroup;
        sg sgVar;
        if (continuationImpl instanceof qd) {
            qdVar = (qd) continuationImpl;
            int i = qdVar.o;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                qdVar.o = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                qdVar = new qd(this, continuationImpl);
            }
        } else {
            qdVar = new qd(this, continuationImpl);
        }
        Object obj = qdVar.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = qdVar.o;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ViewGroup viewGroupE = e();
                if (viewGroupE != null) {
                    rh rhVar = new rh(new tk(), this.g.a);
                    qdVar.j = this;
                    qdVar.k = dVar;
                    qdVar.l = viewGroupE;
                    qdVar.o = 1;
                    Object objA = rhVar.a(qdVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    edVar = this;
                    viewGroup = viewGroupE;
                    obj = objA;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            viewGroup = qdVar.l;
            dVar = qdVar.k;
            edVar = qdVar.j;
            ResultKt.throwOnFailure(obj);
            edVar.m(viewGroup, edVar.i(), dVar, sgVar);
            return Unit.INSTANCE;
        } finally {
            sgVar.a(viewGroup).recycle();
        }
        sgVar = (sg) obj;
    }

    public final void m(ViewGroup viewGroup, String str, k7.d dVar, sg sgVar) throws JSONException {
        String str2;
        String str3;
        List arrayList;
        Integer num;
        int i;
        ni niVar;
        g gVarB;
        Intrinsics.checkNotNullParameter(viewGroup, "root");
        Intrinsics.checkNotNullParameter(dVar, "context");
        Intrinsics.checkNotNullParameter(sgVar, "result");
        Bitmap bitmapA = sgVar.a(viewGroup);
        if (dVar.e.contains(0)) {
            v0 v0Var = this.j;
            Rect rect = dVar.d;
            v0Var.getClass();
            Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
            Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
            v0Var.a(bitmapA, new Rect(0, 0, bitmapA.getWidth(), rect.top));
            jj jjVar = this.k;
            Rect rect2 = dVar.d;
            jjVar.getClass();
            Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
            Intrinsics.checkNotNullParameter(rect2, "scrollContainerRect");
            Rect rect3 = new Rect(0, 0, bitmapA.getWidth(), rect2.top);
            jjVar.b(bitmapA, rect3);
            jjVar.b = rect3.height() + jjVar.b;
        }
        v0 v0Var2 = this.j;
        Rect rect4 = dVar.i;
        v0Var2.getClass();
        Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
        Intrinsics.checkNotNullParameter(rect4, "pageRect");
        v0Var2.a(bitmapA, new Rect(0, rect4.top, bitmapA.getWidth(), rect4.bottom));
        this.k.c(bitmapA, dVar.i);
        if (this.m == null) {
            zd zdVar = dVar.h;
            zd.b bVar = zdVar instanceof zd.b ? (zd.b) zdVar : null;
            if (bVar == null) {
                throw new IllegalStateException("context.config should be ScrollableSnapshotConfig.LongVertical!");
            }
            View view = bVar.a;
            String strH = h();
            str3 = "<set-?>";
            str2 = "screenshot";
            g gVarB2 = this.f.b(viewGroup, ((rm) this.b).f, this.e, sgVar, new a0(viewGroup, false), this.i, new a(view, this));
            gVarB2.a = str;
            Intrinsics.checkNotNullParameter(strH, str3);
            gVarB2.b = strH;
            this.m = gVarB2;
        } else {
            str2 = "screenshot";
            str3 = "<set-?>";
        }
        jj jjVar2 = this.k;
        jjVar2.getClass();
        Bitmap bitmap = jjVar2.a;
        Intrinsics.checkNotNull(bitmap);
        ni niVar2 = new ni(bitmap, jjVar2.c);
        ArrayList<View> arrayList2 = dVar.c;
        Intrinsics.checkNotNullParameter(niVar2, "result");
        Intrinsics.checkNotNullParameter(arrayList2, "itemViews");
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (View view2 : arrayList2) {
            if (view2 instanceof ViewGroup) {
                ni niVar3 = niVar2;
                gVarB = this.f.b((ViewGroup) view2, ((rm) this.b).f, this.e, niVar3, new a0(view2, false), this.i, s2.a);
                niVar = niVar3;
            } else {
                niVar = niVar2;
                j2 j2Var = this.f;
                ci.a[] aVarArr = ((rm) this.b).f;
                a0 a0Var = new a0(view2, false);
                j2Var.getClass();
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(aVarArr, "cVars");
                Intrinsics.checkNotNullParameter(niVar, "viewBitmapProviderResult");
                Intrinsics.checkNotNullParameter(a0Var, "screenGraphParameters");
                g gVar = new g();
                List<q8> listListOf = CollectionsKt.listOf(b9.a(view2, niVar, a0Var, j2Var.b.get()));
                Intrinsics.checkNotNullParameter(listListOf, str3);
                gVar.d = listListOf;
                Intrinsics.checkNotNullParameter(aVarArr, str3);
                gVar.c = aVarArr;
                gVarB = gVar;
            }
            arrayList3.add(gVarB);
            niVar2 = niVar;
        }
        List list = CollectionsKt.toList(arrayList3);
        g gVar2 = this.m;
        if (gVar2 == null || this.n == null) {
            throw new IllegalStateException("Invalid item screen graph");
        }
        Intrinsics.checkNotNull(gVar2);
        q8 q8Var = this.n;
        Intrinsics.checkNotNull(q8Var);
        int i2 = this.k.d;
        Intrinsics.checkNotNullParameter(dVar, "context");
        Intrinsics.checkNotNullParameter(gVar2, "current");
        Intrinsics.checkNotNullParameter(q8Var, "recyclerView");
        Intrinsics.checkNotNullParameter(list, "itemGraphs");
        if (dVar.e.contains(0)) {
            Intrinsics.checkNotNullParameter(q8Var, "recyclerView");
            q8Var.d = CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(q8Var, "recyclerView");
        Intrinsics.checkNotNullParameter(list, "itemGraphs");
        List<q8> list2 = q8Var.d;
        if (list2 == null || (arrayList = CollectionsKt.toMutableList(list2)) == null) {
            arrayList = new ArrayList();
        }
        ArrayList<q8> arrayList4 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList4, ((g) it.next()).d);
        }
        Intrinsics.checkNotNullParameter(arrayList4, "items");
        for (q8 q8Var2 : arrayList4) {
            JSONObject jSONObject = q8Var2.g;
            jSONObject.put("y", jSONObject.getInt("y") + i2);
            List<q8> list3 = q8Var2.d;
            if (list3 != null) {
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(l((q8) it2.next()));
                }
                List listFlatten = CollectionsKt.flatten(arrayList5);
                if (listFlatten != null) {
                    Iterator it3 = listFlatten.iterator();
                    while (it3.hasNext()) {
                        JSONObject jSONObject2 = ((q8) it3.next()).g;
                        jSONObject2.put("y", jSONObject2.getInt("y") + i2);
                    }
                }
            }
        }
        arrayList.addAll(arrayList4);
        q8Var.d = arrayList;
        this.m = gVar2;
        Iterator it4 = dVar.b.iterator();
        if (it4.hasNext()) {
            Integer numValueOf = Integer.valueOf(((Rect) it4.next()).bottom);
            loop5: while (true) {
                num = numValueOf;
                do {
                    if (!it4.hasNext()) {
                        break loop5;
                    } else {
                        numValueOf = Integer.valueOf(((Rect) it4.next()).bottom);
                    }
                } while (num.compareTo(numValueOf) >= 0);
            }
        } else {
            num = null;
        }
        if (num != null) {
            this.k.a(num.intValue());
        }
        if (dVar.e.contains(Integer.valueOf(dVar.f - 1))) {
            v0 v0Var3 = this.j;
            Rect rect5 = dVar.d;
            v0Var3.getClass();
            String str4 = str2;
            Intrinsics.checkNotNullParameter(bitmapA, str4);
            Intrinsics.checkNotNullParameter(rect5, "scrollContainerRect");
            v0Var3.a(bitmapA, new Rect(0, rect5.bottom, bitmapA.getWidth(), bitmapA.getHeight()));
            Bitmap bitmap2 = this.j.c;
            g gVar3 = this.m;
            if (gVar3 == null || bitmap2 == null) {
                throw new IllegalStateException("Invalid screen graph");
            }
            Intrinsics.checkNotNull(gVar3);
            Intrinsics.checkNotNullParameter(gVar3, "screenGraph");
            Intrinsics.checkNotNullParameter(bitmap2, str4);
            String strEncodeToString = "";
            if (this.e.d()) {
                rh.a aVar = new rh.a(bitmap2, false);
                y9 y9Var = this.e;
                Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
                if (bitmap2.getHeight() > 0 && bitmap2.getWidth() > 0) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "stream.toByteArray()");
                    Intrinsics.checkNotNullParameter(byteArray, "imageByteArray");
                    strEncodeToString = Base64.encodeToString(byteArray, 2);
                    Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(imageByteArray, Base64.NO_WRAP)");
                }
                y9Var.c(gVar3, strEncodeToString, aVar, this.h, this.a);
                i = 0;
            } else {
                this.a.h(t1.g.a);
                vg vgVar = this.h;
                Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
                if (bitmap2.getHeight() > 0 && bitmap2.getWidth() > 0) {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    bitmap2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray2, "stream.toByteArray()");
                    Intrinsics.checkNotNullParameter(byteArray2, "imageByteArray");
                    strEncodeToString = Base64.encodeToString(byteArray2, 2);
                    Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(imageByteArray, Base64.NO_WRAP)");
                }
                i = 0;
                vgVar.a(gVar3, strEncodeToString, false);
            }
            this.c = null;
            this.d = null;
            this.m = null;
            this.n = null;
            v0 v0Var4 = this.j;
            v0Var4.c = null;
            v0Var4.d = i;
            v0Var4.a = i;
            v0Var4.b = i;
            jj jjVar3 = this.k;
            jjVar3.a = null;
            jjVar3.b = i;
            jjVar3.c = i;
            jjVar3.d = i;
        }
    }
}
