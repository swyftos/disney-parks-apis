package ak;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nVerticalScrollViewScreenRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalScrollViewScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalScrollViewScreenRecorder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,251:1\n1#2:252\n*E\n"})
public final class sf extends g2<k7.e> {

    @NotNull
    public final xg e;

    @NotNull
    public final y9 f;

    @NotNull
    public final j2 g;

    @NotNull
    public final gg h;

    @NotNull
    public final vg i;

    @NotNull
    public final y6 j;

    @NotNull
    public final oc k;

    @NotNull
    public final v l;

    @NotNull
    public final cj.c m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf(@NotNull po0.d0 d0Var, @NotNull xg xgVar, @NotNull y9 y9Var, @NotNull j2 j2Var, @NotNull gg ggVar, @NotNull vg vgVar, @NotNull p3 p3Var, @NotNull y6 y6Var, @NotNull oc ocVar, @NotNull v vVar) {
        super(d0Var, p3Var);
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(xgVar, "pauseStateGetter");
        Intrinsics.checkNotNullParameter(y9Var, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(j2Var, "treeTraverser");
        Intrinsics.checkNotNullParameter(ggVar, "viewBitmapProviderFactory");
        Intrinsics.checkNotNullParameter(vgVar, "callback");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        Intrinsics.checkNotNullParameter(y6Var, "screenWiseGraphHelper");
        Intrinsics.checkNotNullParameter(ocVar, "screenAppendStrategy");
        Intrinsics.checkNotNullParameter(vVar, "composeScreenGraphGenerator");
        this.e = xgVar;
        this.f = y9Var;
        this.g = j2Var;
        this.h = ggVar;
        this.i = vgVar;
        this.j = y6Var;
        this.k = ocVar;
        this.l = vVar;
        this.m = new cj.c("VerticalScrollViewScreenRecorder");
    }

    @Override // ak.g2
    @NotNull
    public final cj.c a() {
        return this.m;
    }

    @Override // ak.g2
    public final void c(k7 k7Var) {
        k7.e eVar = (k7.e) k7Var;
        Intrinsics.checkNotNullParameter(eVar, "context");
        if (Intrinsics.areEqual(this.c, eVar.a)) {
            return;
        }
        this.d = null;
        this.c = eVar.a;
    }

    @Override // ak.g2
    public final boolean g(k7 k7Var) {
        k7.e eVar = (k7.e) k7Var;
        Intrinsics.checkNotNullParameter(eVar, "context");
        return eVar.d == 0;
    }

    @Override // ak.g2
    public final void j() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ak.g2
    @Nullable
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final Object f(@NotNull k7.e eVar, @NotNull ContinuationImpl continuationImpl) {
        ef efVar;
        sf sfVar;
        ViewGroup viewGroup;
        sg sgVar;
        if (continuationImpl instanceof ef) {
            efVar = (ef) continuationImpl;
            int i = efVar.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                efVar.t = i - Integer.MIN_VALUE;
            } else {
                efVar = new ef(this, continuationImpl);
            }
        } else {
            efVar = new ef(this, continuationImpl);
        }
        Object obj = efVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = efVar.t;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ViewGroup viewGroupE = e();
                if (viewGroupE != null) {
                    rh rhVar = new rh(new tk(), this.h.a);
                    efVar.o = this;
                    efVar.p = eVar;
                    efVar.q = viewGroupE;
                    efVar.t = 1;
                    Object objA = rhVar.a(efVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sfVar = this;
                    viewGroup = viewGroupE;
                    obj = objA;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            viewGroup = efVar.q;
            eVar = efVar.p;
            sfVar = efVar.o;
            ResultKt.throwOnFailure(obj);
            sfVar.m(viewGroup, sfVar.i(), eVar, sgVar);
            return Unit.INSTANCE;
        } finally {
            sgVar.a(viewGroup).recycle();
        }
        sgVar = (sg) obj;
    }

    public final void l(g gVar, Bitmap bitmap) {
        boolean zD = this.f.d();
        String strEncodeToString = ResidentOffersDataFactory.EMPTY_STRING;
        if (zD) {
            rh.a aVar = new rh.a(bitmap, false);
            y9 y9Var = this.f;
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
            y9Var.b(gVar, strEncodeToString, aVar, this.i, this.a);
            return;
        }
        this.a.h(t1.g.a);
        vg vgVar = this.i;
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

    public final void m(@NotNull ViewGroup viewGroup, @Nullable String str, @NotNull k7.e eVar, @NotNull sg sgVar) throws JSONException {
        Object obj;
        JSONObject jSONObject;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(viewGroup, "root");
        Intrinsics.checkNotNullParameter(eVar, "context");
        Intrinsics.checkNotNullParameter(sgVar, "result");
        Bitmap bitmap = this.d;
        Intrinsics.checkNotNullParameter(viewGroup, "root");
        Intrinsics.checkNotNullParameter(eVar, "context");
        Intrinsics.checkNotNullParameter(sgVar, "result");
        Bitmap bitmapA = sgVar.a(viewGroup);
        if (!(eVar.f instanceof zd.b)) {
            throw new IllegalStateException(("SnapshotConfig not supported: " + eVar.f).toString());
        }
        int i = eVar.e;
        if (i != 1) {
            oc ocVar = this.k;
            Rect rect = eVar.c;
            int i2 = eVar.b.y;
            int i3 = eVar.d;
            bitmapA = ocVar.a(bitmap, bitmapA, new l2(rect, i2, i, i3 == 0, i == i3 + 1));
        }
        this.d = bitmapA;
        if (this.e.a.a.get()) {
            this.a.h(t1.d.a);
        } else {
            this.a.h(new t1.e(eVar.d, eVar.e));
        }
        if (eVar.e == eVar.d + 1) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ce ceVar = new ce(eVar, objectRef);
            String strH = h();
            g gVarA = this.g.a(viewGroup, ((rm) this.b).f, this.f, sgVar, new a0(viewGroup, false), this.l, ceVar);
            gVarA.a = str;
            Intrinsics.checkNotNullParameter(strH, "<set-?>");
            gVarA.b = strH;
            Bitmap bitmap2 = this.d;
            if (bitmap2 == null) {
                throw new IllegalStateException("Merged screenshot missing");
            }
            rh.a aVar = new rh.a(bitmap2, true);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            View viewA = eVar.f.a();
            ViewGroup viewGroup2 = viewA instanceof ViewGroup ? (ViewGroup) viewA : null;
            if (viewGroup2 == null) {
                viewGroup2 = viewGroup;
            }
            re reVar = new re(eVar, objectRef2);
            String strH2 = h();
            g gVarA2 = this.g.a(viewGroup2, ((rm) this.b).f, this.f, aVar, new a0(viewGroup2, false), this.l, reVar);
            gVarA2.a = str;
            Intrinsics.checkNotNullParameter(strH2, "<set-?>");
            gVarA2.b = strH2;
            if (objectRef.element == null) {
                View viewA2 = eVar.f.a();
                ViewGroup viewGroup3 = viewA2 instanceof ViewGroup ? (ViewGroup) viewA2 : null;
                if (viewGroup3 == null) {
                    l(gVarA, bitmap2);
                    return;
                }
                int childCount = viewGroup3.getChildCount();
                if (childCount == 0) {
                    l(gVarA, bitmap2);
                    return;
                }
                if (childCount != 1) {
                    throw new IllegalStateException("Invalid scroll container content");
                }
                View childAt = viewGroup3.getChildAt(0);
                q8 q8Var = gVarA2.d.size() == 1 ? gVarA2.d.get(0) : null;
                if ((childAt instanceof ViewGroup) || q8Var == null || (jSONObject = q8Var.c) == null || !jSONObject.has("fullpath")) {
                    throw new IllegalStateException("Invalid single child snapshot");
                }
                this.j.getClass();
                Intrinsics.checkNotNullParameter(gVarA, "fullScreenGraph");
                Intrinsics.checkNotNullParameter(q8Var, "replacement");
                String strG = gj.g.g(q8Var.c, "fullpath");
                if (strG != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(gVarA.d);
                    boolean z = false;
                    while (!arrayList2.isEmpty() && !z) {
                        q8 q8Var2 = (q8) arrayList2.remove(0);
                        List<q8> list = q8Var2.d;
                        if (list != null) {
                            for (q8 q8Var3 : list) {
                                if (Intrinsics.areEqual(strG, gj.g.g(q8Var3.c, "fullpath"))) {
                                    List<q8> list2 = q8Var2.d;
                                    if (list2 != null) {
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                        for (q8 q8Var4 : list2) {
                                            if (Intrinsics.areEqual(q8Var4, q8Var3)) {
                                                q8Var4 = q8Var;
                                            }
                                            arrayList.add(q8Var4);
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                    q8Var2.d = arrayList;
                                    z = true;
                                }
                                arrayList2.add(q8Var3);
                            }
                        }
                    }
                }
                l(gVarA, bitmap2);
                return;
            }
            if (this.d == null || objectRef2.element == null) {
                throw new IllegalStateException("Invalid snapshot");
            }
            y6 y6Var = this.j;
            Rect rect2 = eVar.c;
            int i4 = eVar.b.y;
            int i5 = eVar.e;
            int i10 = eVar.d;
            l2 l2Var = new l2(rect2, i4, i5, i10 == 0, i5 == i10 + 1);
            Rect rect3 = new Rect();
            viewGroup.getGlobalVisibleRect(rect3);
            Unit unit = Unit.INSTANCE;
            Bitmap bitmap3 = this.d;
            Intrinsics.checkNotNull(bitmap3);
            Object obj2 = objectRef2.element;
            Intrinsics.checkNotNull(obj2);
            y6Var.b(l2Var, rect3, bitmap3, (q8) obj2);
            Object obj3 = objectRef.element;
            Intrinsics.checkNotNull(obj3);
            Object obj4 = objectRef2.element;
            Intrinsics.checkNotNull(obj4);
            ((q8) obj3).d = ((q8) obj4).d;
            y6 y6Var2 = this.j;
            Object obj5 = objectRef.element;
            Intrinsics.checkNotNull(obj5);
            q8 q8Var5 = (q8) obj5;
            y6Var2.getClass();
            Intrinsics.checkNotNullParameter(q8Var5, "containerViewJson");
            List<q8> list3 = q8Var5.d;
            if (list3 != null) {
                Iterator<T> it = list3.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        q8 q8Var6 = (q8) next;
                        int i11 = q8Var6.g.getInt("height") + q8Var6.g.getInt("y");
                        do {
                            Object next2 = it.next();
                            q8 q8Var7 = (q8) next2;
                            int i12 = q8Var7.g.getInt("height") + q8Var7.g.getInt("y");
                            if (i11 < i12) {
                                next = next2;
                                i11 = i12;
                            }
                        } while (it.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                q8 q8Var8 = (q8) obj;
                if (q8Var8 != null) {
                    q8Var5.g.put("height", (q8Var8.g.getInt("height") + q8Var8.g.getInt("y")) - q8Var5.g.getInt("y"));
                }
            }
            l(gVarA, bitmap2);
        }
    }
}
