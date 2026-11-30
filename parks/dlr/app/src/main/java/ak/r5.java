package ak;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Base64;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nVerticalComposeLazyScreenRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalComposeLazyScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeLazyScreenRecorder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,256:1\n1549#2:257\n1620#2,3:258\n1549#2:261\n1620#2,3:262\n1549#2:266\n1620#2,3:267\n1549#2:270\n1620#2,3:271\n1#3:265\n*S KotlinDebug\n*F\n+ 1 VerticalComposeLazyScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeLazyScreenRecorder\n*L\n112#1:257\n112#1:258,3\n119#1:261\n119#1:262,3\n187#1:266\n187#1:267,3\n198#1:270\n198#1:271,3\n*E\n"})
public final class r5 extends g2<k7.a> {

    @NotNull
    public final y9 e;

    @NotNull
    public final j2 f;

    @NotNull
    public final gg g;

    @NotNull
    public final vg h;

    @NotNull
    public final v0 i;

    @NotNull
    public final jj j;

    @NotNull
    public final ye k;

    @NotNull
    public final kotlinx.coroutines.l0 l;

    @NotNull
    public final ArrayList m;

    @NotNull
    public final cj.c n;

    @SourceDebugExtension({"SMAP\nVerticalComposeLazyScreenRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalComposeLazyScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeLazyScreenRecorder$LazyListComposeJsonViewProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,256:1\n1549#2:257\n1620#2,3:258\n1855#2,2:261\n*S KotlinDebug\n*F\n+ 1 VerticalComposeLazyScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeLazyScreenRecorder$LazyListComposeJsonViewProcessor\n*L\n234#1:257\n234#1:258,3\n244#1:261,2\n*E\n"})
    public static final class a extends v {

        @NotNull
        public final ArrayList b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull ye yeVar, @NotNull ArrayList arrayList) {
            super(yeVar);
            Intrinsics.checkNotNullParameter(yeVar, "composeInterfaceProvider");
            Intrinsics.checkNotNullParameter(arrayList, "lazyListItems");
            this.b = arrayList;
        }

        @Override // ak.v
        public final void a(@NotNull ui.e eVar) {
            Intrinsics.checkNotNullParameter(eVar, "rootNode");
            b(eVar);
        }

        public final void b(ui.e eVar) {
            if (!(eVar.getNodeType() instanceof ui.e.a.c)) {
                Iterator<T> it = eVar.g().iterator();
                while (it.hasNext()) {
                    b((ui.e) it.next());
                }
                return;
            }
            eVar.g().clear();
            List<ui.e> listG = eVar.g();
            ArrayList<ui.e> arrayList = this.b;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (ui.e eVar2 : arrayList) {
                arrayList2.add(eVar2.a((65531 & 1) != 0 ? eVar2.id : null, (65531 & 2) != 0 ? eVar2.name : null, (65531 & 4) != 0 ? eVar2.parent : eVar, (65531 & 8) != 0 ? eVar2.bounds : null, (65531 & 16) != 0 ? eVar2.posZ : 0.0f, (65531 & 32) != 0 ? eVar2.isVisible : false, (65531 & 64) != 0 ? eVar2.childOrder : 0, (65531 & 128) != 0 ? eVar2.viewAlpha : 0.0f, (65531 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? eVar2.background : null, (65531 & 512) != 0 ? eVar2.bitmap : null, (65531 & 1024) != 0 ? eVar2.children : null, (65531 & RecyclerView.n.FLAG_MOVED) != 0 ? eVar2.nodeType : null, (65531 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 ? eVar2.isClickable : false, (65531 & 8192) != 0 ? eVar2.isEmptyOverlay : false, (65531 & 16384) != 0 ? eVar2.excludeFromGestureRecognition : false, (65531 & 32768) != 0 ? eVar2.scrollWatcher : null));
            }
            listG.addAll(arrayList2);
        }
    }

    public r5() {
        throw null;
    }

    public static ui.e m(ui.e eVar, int i, int i2) {
        Rect rect = new Rect(eVar.getBounds());
        rect.offset(i, i2);
        List<ui.e> listG = eVar.g();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listG, 10));
        Iterator<T> it = listG.iterator();
        while (it.hasNext()) {
            arrayList.add(m((ui.e) it.next(), i, i2));
        }
        return eVar.a((65531 & 1) != 0 ? eVar.id : null, (65531 & 2) != 0 ? eVar.name : null, (65531 & 4) != 0 ? eVar.parent : null, (65531 & 8) != 0 ? eVar.bounds : rect, (65531 & 16) != 0 ? eVar.posZ : 0.0f, (65531 & 32) != 0 ? eVar.isVisible : false, (65531 & 64) != 0 ? eVar.childOrder : 0, (65531 & 128) != 0 ? eVar.viewAlpha : 0.0f, (65531 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? eVar.background : null, (65531 & 512) != 0 ? eVar.bitmap : null, (65531 & 1024) != 0 ? eVar.children : CollectionsKt.toMutableList(arrayList), (65531 & RecyclerView.n.FLAG_MOVED) != 0 ? eVar.nodeType : null, (65531 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 ? eVar.isClickable : false, (65531 & 8192) != 0 ? eVar.isEmptyOverlay : false, (65531 & 16384) != 0 ? eVar.excludeFromGestureRecognition : false, (65531 & 32768) != 0 ? eVar.scrollWatcher : null);
    }

    public static ui.e n(ui.e eVar, ni niVar) {
        String strC;
        if (eVar.getBitmap() != null) {
            Rect bounds = eVar.getBounds();
            strC = niVar.c(bounds.left, bounds.top, bounds.width(), bounds.height());
        } else {
            strC = null;
        }
        String str = strC;
        List<ui.e> listG = eVar.g();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listG, 10));
        Iterator<T> it = listG.iterator();
        while (it.hasNext()) {
            arrayList.add(n((ui.e) it.next(), niVar));
        }
        return eVar.a((65531 & 1) != 0 ? eVar.id : null, (65531 & 2) != 0 ? eVar.name : null, (65531 & 4) != 0 ? eVar.parent : null, (65531 & 8) != 0 ? eVar.bounds : null, (65531 & 16) != 0 ? eVar.posZ : 0.0f, (65531 & 32) != 0 ? eVar.isVisible : false, (65531 & 64) != 0 ? eVar.childOrder : 0, (65531 & 128) != 0 ? eVar.viewAlpha : 0.0f, (65531 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? eVar.background : null, (65531 & 512) != 0 ? eVar.bitmap : str, (65531 & 1024) != 0 ? eVar.children : CollectionsKt.toMutableList(arrayList), (65531 & RecyclerView.n.FLAG_MOVED) != 0 ? eVar.nodeType : null, (65531 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 ? eVar.isClickable : false, (65531 & 8192) != 0 ? eVar.isEmptyOverlay : false, (65531 & 16384) != 0 ? eVar.excludeFromGestureRecognition : false, (65531 & 32768) != 0 ? eVar.scrollWatcher : null);
    }

    public static final void o(r5 r5Var, g gVar, Bitmap bitmap) {
        String strEncodeToString = "";
        if (!r5Var.e.d()) {
            r5Var.a.h(t1.g.a);
            vg vgVar = r5Var.h;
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
            vgVar.a(gVar, strEncodeToString, false);
            return;
        }
        r5Var.n.f("sending to external processor");
        rh.a aVar = new rh.a(bitmap, false);
        y9 y9Var = r5Var.e;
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
        y9Var.b(gVar, strEncodeToString, aVar, r5Var.h, r5Var.a);
    }

    @Override // ak.g2
    @NotNull
    public final cj.c a() {
        return this.n;
    }

    @Override // ak.g2
    public final void c(k7 k7Var) {
        k7.a aVar = (k7.a) k7Var;
        Intrinsics.checkNotNullParameter(aVar, "context");
        if (Intrinsics.areEqual(this.c, aVar.a)) {
            return;
        }
        this.d = null;
        this.c = aVar.a;
    }

    @Override // ak.g2
    public final boolean g(k7 k7Var) {
        k7.a aVar = (k7.a) k7Var;
        Intrinsics.checkNotNullParameter(aVar, "context");
        return aVar.d == 0;
    }

    @Override // ak.g2
    public final void j() {
        this.m.clear();
        v0 v0Var = this.i;
        v0Var.c = null;
        v0Var.d = 0;
        v0Var.a = 0;
        v0Var.b = 0;
        jj jjVar = this.j;
        jjVar.a = null;
        jjVar.b = 0;
        jjVar.c = 0;
        jjVar.d = 0;
        ViewGroup viewGroupE = e();
        if (viewGroupE != null) {
            v0 v0Var2 = this.i;
            int width = viewGroupE.getWidth();
            int height = viewGroupE.getHeight();
            v0Var2.a = width;
            v0Var2.b = height;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ak.g2
    @Nullable
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final Object f(@NotNull k7.a aVar, @NotNull ContinuationImpl continuationImpl) throws Throwable {
        y7 y7Var;
        r5 r5Var;
        ViewGroup viewGroup;
        k7.a aVar2;
        sg sgVar;
        Throwable th2;
        ViewGroup viewGroup2;
        sg sgVar2;
        kotlinx.coroutines.l0 l0Var;
        k8 k8Var;
        if (continuationImpl instanceof y7) {
            y7Var = (y7) continuationImpl;
            int i = y7Var.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                y7Var.t = i - Integer.MIN_VALUE;
            } else {
                y7Var = new y7(this, continuationImpl);
            }
        } else {
            y7Var = new y7(this, continuationImpl);
        }
        Object obj = y7Var.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = y7Var.t;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ViewGroup viewGroupE = e();
                    if (viewGroupE != null) {
                        rh rhVar = new rh(new tk(), this.g.a);
                        y7Var.o = this;
                        y7Var.p = aVar;
                        y7Var.q = viewGroupE;
                        y7Var.t = 1;
                        Object objA = rhVar.a(y7Var);
                        if (objA != coroutine_suspended) {
                            r5Var = this;
                            viewGroup = viewGroupE;
                            obj = objA;
                        }
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sgVar2 = (sg) y7Var.p;
                    viewGroup2 = (ViewGroup) y7Var.o;
                    try {
                        ResultKt.throwOnFailure(obj);
                        sgVar2.a(viewGroup2).recycle();
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th2 = th3;
                        sgVar2.a(viewGroup2).recycle();
                        throw th2;
                    }
                }
                ViewGroup viewGroup3 = y7Var.q;
                aVar = (k7.a) y7Var.p;
                r5 r5Var2 = (r5) y7Var.o;
                ResultKt.throwOnFailure(obj);
                viewGroup = viewGroup3;
                r5Var = r5Var2;
                y7Var.q = null;
                y7Var.t = 2;
                if (kotlinx.coroutines.i.g(l0Var, k8Var, y7Var) != coroutine_suspended) {
                    viewGroup2 = viewGroup;
                    sgVar2 = sgVar;
                    sgVar2.a(viewGroup2).recycle();
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th2 = th4;
                viewGroup2 = viewGroup;
                sgVar2 = sgVar;
                sgVar2.a(viewGroup2).recycle();
                throw th2;
            }
            l0Var = r5Var.l;
            k8Var = new k8(r5Var, viewGroup, aVar2, sgVar, null);
            y7Var.o = viewGroup;
            y7Var.p = sgVar;
        } catch (Throwable th5) {
            th2 = th5;
        }
        aVar2 = aVar;
        sgVar = (sg) obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b5, code lost:
    
        if (kotlinx.coroutines.i.g(r14, r4, r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, sg sgVar, ContinuationImpl continuationImpl) {
        n6 n6Var;
        Bitmap bitmap;
        Object obj;
        r5 r5Var;
        if (continuationImpl instanceof n6) {
            n6Var = (n6) continuationImpl;
            int i = n6Var.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                n6Var.s = i - Integer.MIN_VALUE;
            } else {
                n6Var = new n6(this, continuationImpl);
            }
        } else {
            n6Var = new n6(this, continuationImpl);
        }
        Object obj2 = n6Var.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = n6Var.s;
        if (i2 != 0) {
            if (i2 == 1) {
                Bitmap bitmap2 = n6Var.p;
                r5 r5Var2 = n6Var.o;
                ResultKt.throwOnFailure(obj2);
                bitmap = bitmap2;
                r5Var = r5Var2;
                obj = obj2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj2);
        this.n.f("creating screen graph");
        bitmap = this.i.c;
        if (bitmap == null) {
            throw new IllegalStateException("Can not generate screen preview!");
        }
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            str = "";
        }
        m7 m7Var = new m7(arrayList);
        n6Var.o = this;
        n6Var.p = bitmap;
        n6Var.s = 1;
        Object objG = kotlinx.coroutines.i.g(kotlinx.coroutines.g1.c(), new c6(this, sgVar, m7Var, str, null), n6Var);
        if (objG != coroutine_suspended) {
            obj = objG;
            r5Var = this;
        }
        return coroutine_suspended;
        g gVar = (g) obj;
        if (gVar == null) {
            throw new IllegalStateException("Can not generate screen graph!");
        }
        r5Var.m.clear();
        v0 v0Var = r5Var.i;
        v0Var.c = null;
        v0Var.d = 0;
        v0Var.a = 0;
        v0Var.b = 0;
        jj jjVar = r5Var.j;
        jjVar.a = null;
        jjVar.b = 0;
        jjVar.c = 0;
        jjVar.d = 0;
        r5Var.n.f("sending screen graph");
        kotlinx.coroutines.p2 p2VarC = kotlinx.coroutines.g1.c();
        b7 b7Var = new b7(r5Var, gVar, bitmap, null);
        n6Var.o = null;
        n6Var.p = null;
        n6Var.s = 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(zm0.d0 d0Var, y9 y9Var, j2 j2Var, gg ggVar, vg vgVar, p3 p3Var, v0 v0Var, jj jjVar, ye yeVar) {
        super(d0Var, p3Var);
        kotlinx.coroutines.l0 l0VarA = kotlinx.coroutines.g1.a();
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(y9Var, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(j2Var, "treeTraverser");
        Intrinsics.checkNotNullParameter(ggVar, "viewBitmapProviderFactory");
        Intrinsics.checkNotNullParameter(vgVar, "callback");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        Intrinsics.checkNotNullParameter(v0Var, "previewBitmapBuilder");
        Intrinsics.checkNotNullParameter(jjVar, "mergedScreenshotsBitmapBuilder");
        Intrinsics.checkNotNullParameter(yeVar, "composeInterfaceProvider");
        Intrinsics.checkNotNullParameter(l0VarA, "recorderDispatcher");
        this.e = y9Var;
        this.f = j2Var;
        this.g = ggVar;
        this.h = vgVar;
        this.i = v0Var;
        this.j = jjVar;
        this.k = yeVar;
        this.l = l0VarA;
        this.m = new ArrayList();
        this.n = new cj.c("VerticalComposeLazyRecorder");
    }
}
