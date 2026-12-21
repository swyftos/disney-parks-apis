package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.api.model.CustomVar;
import com.contentsquare.android.core.features.logging.Logger;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.a8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nVerticalRecyclerViewScreenRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalRecyclerViewScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalRecyclerViewScreenRecorder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,276:1\n1#2:277\n1#2:293\n1#2:299\n1549#3:278\n1620#3,3:279\n1360#3:282\n1446#3,5:283\n1549#3:288\n1620#3,3:289\n2634#3:292\n1549#3:294\n1620#3,3:295\n2634#3:298\n*S KotlinDebug\n*F\n+ 1 VerticalRecyclerViewScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalRecyclerViewScreenRecorder\n*L\n245#1:293\n247#1:299\n178#1:278\n178#1:279,3\n226#1:282\n226#1:283,5\n238#1:288\n238#1:289,3\n245#1:292\n247#1:294\n247#1:295,3\n247#1:298\n*E\n"})
public final class C0133a8 extends AbstractC0130a5<AbstractC0161d6.d> {

    @NotNull
    public final K1 e;

    @NotNull
    public final H7 f;

    @NotNull
    public final C0173e8 g;

    @NotNull
    public final N0 h;

    @NotNull
    public final Function2<View, InterfaceC0183f8, AbstractC0149c4> i;

    @NotNull
    public final C0139b4 j;

    @NotNull
    public final C0138b3 k;

    @NotNull
    public final Logger l;

    @Nullable
    public U4 m;

    @Nullable
    public G2 n;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.a8$a */
    public static final class a extends Lambda implements Function2<View, G2, Unit> {
        public final /* synthetic */ View a;
        public final /* synthetic */ C0133a8 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, C0133a8 c0133a8) {
            super(2);
            this.a = view;
            this.b = c0133a8;
        }

        public final Object invoke(Object obj, Object obj2) {
            View view = (View) obj;
            G2 g2 = (G2) obj2;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(g2, "jsonView");
            if (Intrinsics.areEqual(view, this.a)) {
                this.b.n = g2;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.a8$b */
    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalRecyclerViewScreenRecorder", f = "VerticalRecyclerViewScreenRecorder.kt", i = {0, 0, 0}, l = {73}, m = "runRecorder", n = {"this", CoreConstants.CONTEXT_SCOPE_VALUE, "root"}, s = {"L$0", "L$1", "L$2"})
    public static final class b extends ContinuationImpl {
        public C0133a8 a;
        public AbstractC0161d6.d b;
        public ViewGroup c;
        public /* synthetic */ Object d;
        public int f;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return C0133a8.this.a((AbstractC0161d6.d) null, (Continuation<? super Unit>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0133a8(@NotNull MutableStateFlow mutableStateFlow, @NotNull K1 k1, @NotNull H7 h7, @NotNull C0173e8 c0173e8, @NotNull Z0 z0, @NotNull InterfaceC0336v2 interfaceC0336v2, @NotNull C0334v0 c0334v0, @NotNull C0139b4 c0139b4, @NotNull C0138b3 c0138b3) {
        super(mutableStateFlow, interfaceC0336v2);
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(k1, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(h7, "treeTraverser");
        Intrinsics.checkNotNullParameter(c0173e8, "viewBitmapProviderFactory");
        Intrinsics.checkNotNullParameter(z0, "callback");
        Intrinsics.checkNotNullParameter(interfaceC0336v2, "glassPane");
        Intrinsics.checkNotNullParameter(c0334v0, "composeScreenGraphGenerator");
        Intrinsics.checkNotNullParameter(c0139b4, "previewBitmapBuilder");
        Intrinsics.checkNotNullParameter(c0138b3, "mergedScreenshotsBitmapBuilder");
        this.e = k1;
        this.f = h7;
        this.g = c0173e8;
        this.h = z0;
        this.i = c0334v0;
        this.j = c0139b4;
        this.k = c0138b3;
        this.l = new Logger("VerticalRecyclerViewScreenRecorder");
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final void a(AbstractC0161d6 abstractC0161d6) {
        AbstractC0161d6.d dVar = (AbstractC0161d6.d) abstractC0161d6;
        Intrinsics.checkNotNullParameter(dVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        if (Intrinsics.areEqual(this.c, dVar.a)) {
            return;
        }
        this.c = null;
        this.d = null;
        this.m = null;
        this.n = null;
        C0139b4 c0139b4 = this.j;
        c0139b4.c = null;
        c0139b4.d = 0;
        c0139b4.a = 0;
        c0139b4.b = 0;
        C0138b3 c0138b3 = this.k;
        c0138b3.a = null;
        c0138b3.b = 0;
        c0138b3.c = 0;
        c0138b3.d = 0;
        this.c = dVar.a;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final boolean b(AbstractC0161d6 abstractC0161d6) {
        AbstractC0161d6.d dVar = (AbstractC0161d6.d) abstractC0161d6;
        Intrinsics.checkNotNullParameter(dVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        return dVar.e.contains(0);
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final void e() {
        ViewGroup viewGroupB = b();
        if (viewGroupB != null) {
            C0139b4 c0139b4 = this.j;
            int width = viewGroupB.getWidth();
            int height = viewGroupB.getHeight();
            c0139b4.a = width;
            c0139b4.b = height;
        }
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final /* bridge */ /* synthetic */ Object b(AbstractC0161d6 abstractC0161d6, Continuation continuation) {
        return a((AbstractC0161d6.d) abstractC0161d6, (Continuation<? super Unit>) continuation);
    }

    @VisibleForTesting
    @NotNull
    public static ArrayList a(@NotNull G2 g2) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(g2, "view");
        ArrayList arrayList = new ArrayList();
        arrayList.add(g2);
        List<G2> list = g2.c;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(a((G2) it.next()));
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

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    @NotNull
    public final Logger a() {
        return this.l;
    }

    @VisibleForTesting
    public final void a(@NotNull ViewGroup viewGroup, @Nullable String str, @NotNull AbstractC0161d6.d dVar, @NotNull InterfaceC0183f8 interfaceC0183f8) throws JSONException {
        String str2;
        String str3;
        List arrayList;
        Integer num;
        int i;
        U4 u4A;
        Intrinsics.checkNotNullParameter(viewGroup, "root");
        Intrinsics.checkNotNullParameter(dVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(interfaceC0183f8, "result");
        Bitmap bitmapA = interfaceC0183f8.a((View) viewGroup);
        if (dVar.e.contains(0)) {
            C0139b4 c0139b4 = this.j;
            Rect rect = dVar.d;
            c0139b4.getClass();
            Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
            Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
            c0139b4.a(bitmapA, new Rect(0, 0, bitmapA.getWidth(), rect.top));
            C0138b3 c0138b3 = this.k;
            Rect rect2 = dVar.d;
            c0138b3.getClass();
            Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
            Intrinsics.checkNotNullParameter(rect2, "scrollContainerRect");
            Rect rect3 = new Rect(0, 0, bitmapA.getWidth(), rect2.top);
            c0138b3.a(bitmapA, rect3);
            c0138b3.b = rect3.height() + c0138b3.b;
        }
        C0139b4 c0139b5 = this.j;
        Rect rect4 = dVar.i;
        c0139b5.getClass();
        Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
        Intrinsics.checkNotNullParameter(rect4, "pageRect");
        c0139b5.a(bitmapA, new Rect(0, rect4.top, bitmapA.getWidth(), rect4.bottom));
        this.k.b(bitmapA, dVar.i);
        if (this.m == null) {
            AbstractC0348w5 abstractC0348w5 = dVar.h;
            AbstractC0348w5.b bVar = abstractC0348w5 instanceof AbstractC0348w5.b ? (AbstractC0348w5.b) abstractC0348w5 : null;
            if (bVar == null) {
                throw new IllegalStateException("context.config should be ScrollableSnapshotConfig.LongVertical!");
            }
            View view = bVar.a;
            String strC = c();
            str3 = "<set-?>";
            str2 = "screenshot";
            U4 u4A2 = this.f.a(viewGroup, ((C0227k2) this.b).f, this.e, interfaceC0183f8, new W4(viewGroup, false), this.i, new a(view, this));
            u4A2.a = str;
            Intrinsics.checkNotNullParameter(strC, str3);
            u4A2.b = strC;
            this.m = u4A2;
        } else {
            str2 = "screenshot";
            str3 = "<set-?>";
        }
        C0138b3 c0138b4 = this.k;
        c0138b4.getClass();
        Bitmap bitmap = c0138b4.a;
        Intrinsics.checkNotNull(bitmap);
        C0223j8 c0223j8 = new C0223j8(bitmap, c0138b4.c);
        List<View> list = dVar.c;
        Intrinsics.checkNotNullParameter(c0223j8, "result");
        Intrinsics.checkNotNullParameter(list, "itemViews");
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (View view2 : list) {
            if (view2 instanceof ViewGroup) {
                u4A = this.f.a((ViewGroup) view2, ((C0227k2) this.b).f, this.e, c0223j8, new W4(view2, false), this.i, I7.a);
            } else {
                H7 h7 = this.f;
                CustomVar[] customVarArr = ((C0227k2) this.b).f;
                W4 w4 = new W4(view2, false);
                h7.getClass();
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(customVarArr, "cVars");
                Intrinsics.checkNotNullParameter(c0223j8, "viewBitmapProviderResult");
                Intrinsics.checkNotNullParameter(w4, "screenGraphParameters");
                U4 u4 = new U4();
                List<G2> listListOf = CollectionsKt.listOf(H2.a(view2, c0223j8, w4, h7.b.get()));
                Intrinsics.checkNotNullParameter(listListOf, str3);
                u4.d = listListOf;
                Intrinsics.checkNotNullParameter(customVarArr, str3);
                u4.c = customVarArr;
                u4A = u4;
            }
            arrayList2.add(u4A);
        }
        List list2 = CollectionsKt.toList(arrayList2);
        U4 u5 = this.m;
        if (u5 != null && this.n != null) {
            Intrinsics.checkNotNull(u5);
            G2 g2 = this.n;
            Intrinsics.checkNotNull(g2);
            int i2 = this.k.d;
            Intrinsics.checkNotNullParameter(dVar, CoreConstants.CONTEXT_SCOPE_VALUE);
            Intrinsics.checkNotNullParameter(u5, InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT);
            Intrinsics.checkNotNullParameter(g2, "recyclerView");
            Intrinsics.checkNotNullParameter(list2, "itemGraphs");
            if (dVar.e.contains(0)) {
                Intrinsics.checkNotNullParameter(g2, "recyclerView");
                g2.c = CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(g2, "recyclerView");
            Intrinsics.checkNotNullParameter(list2, "itemGraphs");
            List<G2> list3 = g2.c;
            if (list3 == null || (arrayList = CollectionsKt.toMutableList(list3)) == null) {
                arrayList = new ArrayList();
            }
            ArrayList<G2> arrayList3 = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList3, ((U4) it.next()).d);
            }
            Intrinsics.checkNotNullParameter(arrayList3, "items");
            for (G2 g3 : arrayList3) {
                JSONObject jSONObject = g3.f;
                jSONObject.put("y", jSONObject.getInt("y") + i2);
                List<G2> list4 = g3.c;
                if (list4 != null) {
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(a((G2) it2.next()));
                    }
                    List listFlatten = CollectionsKt.flatten(arrayList4);
                    if (listFlatten != null) {
                        Iterator it3 = listFlatten.iterator();
                        while (it3.hasNext()) {
                            JSONObject jSONObject2 = ((G2) it3.next()).f;
                            jSONObject2.put("y", jSONObject2.getInt("y") + i2);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
            g2.c = arrayList;
            this.m = u5;
            Iterator<T> it4 = dVar.b.iterator();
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
                C0139b4 c0139b6 = this.j;
                Rect rect5 = dVar.d;
                c0139b6.getClass();
                Intrinsics.checkNotNullParameter(bitmapA, str2);
                Intrinsics.checkNotNullParameter(rect5, "scrollContainerRect");
                c0139b6.a(bitmapA, new Rect(0, rect5.bottom, bitmapA.getWidth(), bitmapA.getHeight()));
                Bitmap bitmap2 = this.j.c;
                U4 u6 = this.m;
                if (u6 != null && bitmap2 != null) {
                    Intrinsics.checkNotNull(u6);
                    Intrinsics.checkNotNullParameter(u6, "screenGraph");
                    Intrinsics.checkNotNullParameter(bitmap2, str2);
                    String strEncodeToString = "";
                    if (this.e.b()) {
                        C0203h8.a aVar = new C0203h8.a(bitmap2, false);
                        K1 k1 = this.e;
                        Intrinsics.checkNotNullParameter(bitmap2, "bitmap");
                        if (bitmap2.getHeight() > 0 && bitmap2.getWidth() > 0) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            bitmap2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            Intrinsics.checkNotNullExpressionValue(byteArray, "stream.toByteArray()");
                            Intrinsics.checkNotNullParameter(byteArray, "imageByteArray");
                            String strEncodeToString2 = Base64.encodeToString(byteArray, 2);
                            Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(imageByteArray, Base64.NO_WRAP)");
                            strEncodeToString = strEncodeToString2;
                        }
                        k1.a(u6, strEncodeToString, aVar, this.h, this.a);
                        i = 0;
                    } else {
                        this.a.tryEmit(Z4.g.a);
                        N0 n0 = this.h;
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
                        n0.a(u6, strEncodeToString, false);
                    }
                    this.c = null;
                    this.d = null;
                    this.m = null;
                    this.n = null;
                    C0139b4 c0139b7 = this.j;
                    c0139b7.c = null;
                    c0139b7.d = i;
                    c0139b7.a = i;
                    c0139b7.b = i;
                    C0138b3 c0138b5 = this.k;
                    c0138b5.a = null;
                    c0138b5.b = i;
                    c0138b5.c = i;
                    c0138b5.d = i;
                    return;
                }
                throw new IllegalStateException("Invalid screen graph");
            }
            return;
        }
        throw new IllegalStateException("Invalid item screen graph");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @VisibleForTesting(otherwise = 4)
    @Nullable
    public final Object a(@NotNull AbstractC0161d6.d dVar, @NotNull Continuation<? super Unit> continuation) {
        b bVar;
        C0133a8 c0133a8;
        ViewGroup viewGroup;
        InterfaceC0183f8 interfaceC0183f8;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.f = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.f;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ViewGroup viewGroupB = b();
                if (viewGroupB != null) {
                    C0203h8 c0203h8 = new C0203h8(new S3(), this.g.a);
                    bVar.a = this;
                    bVar.b = dVar;
                    bVar.c = viewGroupB;
                    bVar.f = 1;
                    Object objA = c0203h8.a(bVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c0133a8 = this;
                    viewGroup = viewGroupB;
                    obj = objA;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            viewGroup = bVar.c;
            dVar = bVar.b;
            c0133a8 = bVar.a;
            ResultKt.throwOnFailure(obj);
            c0133a8.a(viewGroup, c0133a8.d(), dVar, interfaceC0183f8);
            return Unit.INSTANCE;
        } finally {
            interfaceC0183f8.a((View) viewGroup).recycle();
        }
        interfaceC0183f8 = (InterfaceC0183f8) obj;
    }
}
