package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.contentsquare.android.api.Currencies;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
import com.contentsquare.android.core.communication.compose.ViewNode;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@SourceDebugExtension({"SMAP\nVerticalComposeLazyScreenRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalComposeLazyScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeLazyScreenRecorder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,257:1\n1549#2:258\n1620#2,3:259\n1549#2:262\n1620#2,3:263\n1549#2:267\n1620#2,3:268\n1549#2:271\n1620#2,3:272\n1#3:266\n*S KotlinDebug\n*F\n+ 1 VerticalComposeLazyScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeLazyScreenRecorder\n*L\n112#1:258\n112#1:259,3\n119#1:262\n119#1:263,3\n184#1:267\n184#1:268,3\n199#1:271\n199#1:272,3\n*E\n"})
public final class Q7 extends AbstractC0100a5<AbstractC0131d6.a> {

    @NotNull
    public final K1 e;

    @NotNull
    public final H7 f;

    @NotNull
    public final C0143e8 g;

    @NotNull
    public final N0 h;

    @NotNull
    public final C0109b4 i;

    @NotNull
    public final C0108b3 j;

    @NotNull
    public final InterfaceC0139e4<ComposeInterface> k;

    @NotNull
    public final CoroutineDispatcher l;

    @NotNull
    public final ArrayList m;

    @NotNull
    public final Logger n;

    @VisibleForTesting
    @SourceDebugExtension({"SMAP\nVerticalComposeLazyScreenRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalComposeLazyScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeLazyScreenRecorder$LazyListComposeJsonViewProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1549#2:258\n1620#2,3:259\n1855#2,2:262\n*S KotlinDebug\n*F\n+ 1 VerticalComposeLazyScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeLazyScreenRecorder$LazyListComposeJsonViewProcessor\n*L\n235#1:258\n235#1:259,3\n245#1:262,2\n*E\n"})
    public static final class a extends C0304v0 {

        @NotNull
        public final List<ViewNode> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull InterfaceC0139e4<ComposeInterface> interfaceC0139e4, @NotNull List<ViewNode> list) {
            super(interfaceC0139e4);
            Intrinsics.checkNotNullParameter(interfaceC0139e4, "composeInterfaceProvider");
            Intrinsics.checkNotNullParameter(list, "lazyListItems");
            this.b = list;
        }

        @Override // com.contentsquare.android.sdk.C0304v0
        @VisibleForTesting(otherwise = 4)
        public final void a(@NotNull ViewNode viewNode) {
            Intrinsics.checkNotNullParameter(viewNode, "rootNode");
            b(viewNode);
        }

        public final void b(ViewNode viewNode) {
            if (!(viewNode.getNodeType() instanceof ViewNode.NodeType.VerticalLazyContainer)) {
                Iterator<T> it = viewNode.getChildren().iterator();
                while (it.hasNext()) {
                    b((ViewNode) it.next());
                }
                return;
            }
            viewNode.getChildren().clear();
            List<ViewNode> children = viewNode.getChildren();
            List<ViewNode> list = this.b;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ViewNode viewNode2 : list) {
                arrayList.add(viewNode2.copy((32763 & 1) != 0 ? viewNode2.id : null, (32763 & 2) != 0 ? viewNode2.name : null, (32763 & 4) != 0 ? viewNode2.parent : viewNode, (32763 & 8) != 0 ? viewNode2.bounds : null, (32763 & 16) != 0 ? viewNode2.posZ : 0.0f, (32763 & 32) != 0 ? viewNode2.isVisible : false, (32763 & 64) != 0 ? viewNode2.childOrder : 0, (32763 & 128) != 0 ? viewNode2.viewAlpha : 0.0f, (32763 & 256) != 0 ? viewNode2.background : null, (32763 & Currencies.OMR) != 0 ? viewNode2.bitmap : null, (32763 & 1024) != 0 ? viewNode2.children : null, (32763 & 2048) != 0 ? viewNode2.nodeType : null, (32763 & 4096) != 0 ? viewNode2.isClickable : false, (32763 & 8192) != 0 ? viewNode2.isEmptyOverlay : false, (32763 & 16384) != 0 ? viewNode2.excludeFromGestureRecognition : false));
            }
            children.addAll(arrayList);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder", f = "VerticalComposeLazyScreenRecorder.kt", i = {0, 0}, l = {140, 148}, m = "handleLastSnapshot", n = {"this", "previewBitmap"}, s = {"L$0", "L$1"})
    public static final class b extends ContinuationImpl {
        public Q7 a;
        public Bitmap b;
        public /* synthetic */ Object c;
        public int e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return Q7.this.a((String) null, (InterfaceC0153f8) null, (Continuation<? super Unit>) this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder$handleLastSnapshot$2", f = "VerticalComposeLazyScreenRecorder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ U4 b;
        public final /* synthetic */ Bitmap c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(U4 u4, Bitmap bitmap, Continuation<? super c> continuation) {
            super(2, continuation);
            this.b = u4;
            this.c = bitmap;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return Q7.this.new c(this.b, this.c, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            Q7.a(Q7.this, this.b, this.c);
            return Unit.INSTANCE;
        }
    }

    public static final class d extends Lambda implements Function2<View, G2, Unit> {
        public final /* synthetic */ List<G2> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ArrayList arrayList) {
            super(2);
            this.a = arrayList;
        }

        public final Object invoke(Object obj, Object obj2) {
            G2 g2 = (G2) obj2;
            Intrinsics.checkNotNullParameter((View) obj, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(g2, "json");
            if (g2.h == G2.a.ANDROID_COMPOSE_VIEW) {
                this.a.add(g2);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder", f = "VerticalComposeLazyScreenRecorder.kt", i = {0, 0, 0, 1, 1}, l = {SyslogConstants.LOG_AUTHPRIV, 82}, m = "runRecorder", n = {"this", CoreConstants.CONTEXT_SCOPE_VALUE, "root", "root", "result"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    public static final class e extends ContinuationImpl {
        public Object a;
        public Object b;
        public ViewGroup c;
        public /* synthetic */ Object d;
        public int f;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return Q7.this.a((AbstractC0131d6.a) null, (Continuation<? super Unit>) this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder$runRecorder$2$1", f = "VerticalComposeLazyScreenRecorder.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ ViewGroup c;
        public final /* synthetic */ AbstractC0131d6.a d;
        public final /* synthetic */ InterfaceC0153f8 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ViewGroup viewGroup, AbstractC0131d6.a aVar, InterfaceC0153f8 interfaceC0153f8, Continuation<? super f> continuation) {
            super(2, continuation);
            this.c = viewGroup;
            this.d = aVar;
            this.e = interfaceC0153f8;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return Q7.this.new f(this.c, this.d, this.e, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x018c  */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Integer num;
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Q7 q7 = Q7.this;
                ViewGroup viewGroup = this.c;
                String strD = q7.d();
                AbstractC0131d6.a aVar = this.d;
                InterfaceC0153f8 interfaceC0153f8 = this.e;
                this.a = 1;
                Bitmap bitmapA = interfaceC0153f8.a((View) viewGroup);
                if (aVar.d == 0) {
                    C0109b4 c0109b4 = q7.i;
                    Rect rect = aVar.e;
                    c0109b4.getClass();
                    Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
                    Intrinsics.checkNotNullParameter(rect, "scrollContainerRect");
                    c0109b4.a(bitmapA, new Rect(0, 0, bitmapA.getWidth(), rect.top));
                    C0108b3 c0108b3 = q7.j;
                    Rect rect2 = aVar.e;
                    c0108b3.getClass();
                    Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
                    Intrinsics.checkNotNullParameter(rect2, "scrollContainerRect");
                    Rect rect3 = new Rect(0, 0, bitmapA.getWidth(), rect2.top);
                    c0108b3.a(bitmapA, rect3);
                    c0108b3.b = rect3.height() + c0108b3.b;
                }
                C0109b4 c0109b5 = q7.i;
                Rect rect4 = aVar.g;
                c0109b5.getClass();
                Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
                Intrinsics.checkNotNullParameter(rect4, "pageRect");
                c0109b5.a(bitmapA, new Rect(0, rect4.top, bitmapA.getWidth(), rect4.bottom));
                q7.j.b(bitmapA, aVar.g);
                C0108b3 c0108b4 = q7.j;
                c0108b4.getClass();
                Bitmap bitmap = c0108b4.a;
                Intrinsics.checkNotNull(bitmap);
                C0193j8 c0193j8 = new C0193j8(bitmap, c0108b4.c);
                int i2 = q7.j.d;
                List<ViewNode> list = aVar.f;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Q7.a(Q7.a((ViewNode) it.next(), c0193j8), 0, i2));
                }
                Logger logger = q7.n;
                StringBuilder sb = new StringBuilder("processed items: ");
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Boxing.boxInt(((ViewNode) it2.next()).getChildOrder()));
                }
                sb.append(arrayList2);
                logger.d(sb.toString());
                q7.m.addAll(arrayList);
                Iterator<T> it3 = aVar.f.iterator();
                if (it3.hasNext()) {
                    Integer numBoxInt = Boxing.boxInt(((ViewNode) it3.next()).getBounds().bottom);
                    while (it3.hasNext()) {
                        Integer numBoxInt2 = Boxing.boxInt(((ViewNode) it3.next()).getBounds().bottom);
                        if (numBoxInt.compareTo(numBoxInt2) < 0) {
                            numBoxInt = numBoxInt2;
                        }
                    }
                    num = numBoxInt;
                } else {
                    num = null;
                }
                if (num != null) {
                    q7.j.a(num.intValue());
                }
                if (aVar.h) {
                    C0109b4 c0109b6 = q7.i;
                    Rect rect5 = aVar.e;
                    c0109b6.getClass();
                    Intrinsics.checkNotNullParameter(bitmapA, "screenshot");
                    Intrinsics.checkNotNullParameter(rect5, "scrollContainerRect");
                    c0109b6.a(bitmapA, new Rect(0, rect5.bottom, bitmapA.getWidth(), bitmapA.getHeight()));
                    objA = q7.a(strD, interfaceC0153f8, (Continuation<? super Unit>) this);
                    if (objA != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objA = Unit.INSTANCE;
                    }
                } else {
                    objA = Unit.INSTANCE;
                }
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public Q7() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q7(MutableStateFlow mutableStateFlow, K1 k1, H7 h7, C0143e8 c0143e8, Z0 z0, InterfaceC0306v2 interfaceC0306v2, C0109b4 c0109b4, C0108b3 c0108b3, T2 t2) {
        super(mutableStateFlow, interfaceC0306v2);
        CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(k1, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(h7, "treeTraverser");
        Intrinsics.checkNotNullParameter(c0143e8, "viewBitmapProviderFactory");
        Intrinsics.checkNotNullParameter(z0, "callback");
        Intrinsics.checkNotNullParameter(interfaceC0306v2, "glassPane");
        Intrinsics.checkNotNullParameter(c0109b4, "previewBitmapBuilder");
        Intrinsics.checkNotNullParameter(c0108b3, "mergedScreenshotsBitmapBuilder");
        Intrinsics.checkNotNullParameter(t2, "composeInterfaceProvider");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "recorderDispatcher");
        this.e = k1;
        this.f = h7;
        this.g = c0143e8;
        this.h = z0;
        this.i = c0109b4;
        this.j = c0108b3;
        this.k = t2;
        this.l = coroutineDispatcher;
        this.m = new ArrayList();
        this.n = new Logger("VerticalComposeLazyRecorder");
    }

    public static final void a(Q7 q7, U4 u4, Bitmap bitmap) {
        String strEncodeToString = "";
        if (!q7.e.b()) {
            q7.a.tryEmit(Z4.g.a);
            N0 n0 = q7.h;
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
            n0.a(u4, strEncodeToString, false);
            return;
        }
        q7.n.d("sending to external processor");
        C0173h8.a aVar = new C0173h8.a(bitmap, false);
        K1 k1 = q7.e;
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
        k1.a(u4, strEncodeToString, aVar, q7.h, q7.a);
    }

    @Override // com.contentsquare.android.sdk.AbstractC0100a5
    public final boolean b(AbstractC0131d6 abstractC0131d6) {
        AbstractC0131d6.a aVar = (AbstractC0131d6.a) abstractC0131d6;
        Intrinsics.checkNotNullParameter(aVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        return aVar.d == 0;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0100a5
    public final void e() {
        this.m.clear();
        C0109b4 c0109b4 = this.i;
        c0109b4.c = null;
        c0109b4.d = 0;
        c0109b4.a = 0;
        c0109b4.b = 0;
        C0108b3 c0108b3 = this.j;
        c0108b3.a = null;
        c0108b3.b = 0;
        c0108b3.c = 0;
        c0108b3.d = 0;
        ViewGroup viewGroupB = b();
        if (viewGroupB != null) {
            C0109b4 c0109b5 = this.i;
            int width = viewGroupB.getWidth();
            int height = viewGroupB.getHeight();
            c0109b5.a = width;
            c0109b5.b = height;
        }
    }

    @Override // com.contentsquare.android.sdk.AbstractC0100a5
    public final /* bridge */ /* synthetic */ Object b(AbstractC0131d6 abstractC0131d6, Continuation continuation) {
        return a((AbstractC0131d6.a) abstractC0131d6, (Continuation<? super Unit>) continuation);
    }

    @Override // com.contentsquare.android.sdk.AbstractC0100a5
    public final void a(AbstractC0131d6 abstractC0131d6) {
        AbstractC0131d6.a aVar = (AbstractC0131d6.a) abstractC0131d6;
        Intrinsics.checkNotNullParameter(aVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        if (Intrinsics.areEqual(this.c, aVar.a)) {
            return;
        }
        this.d = null;
        this.c = aVar.a;
    }

    public static ViewNode a(ViewNode viewNode, C0193j8 c0193j8) {
        Rect bounds = viewNode.getBounds();
        String strA = c0193j8.a(bounds.left, bounds.top, bounds.width(), bounds.height());
        List<ViewNode> children = viewNode.getChildren();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(children, 10));
        String str = strA;
        for (ViewNode viewNode2 : children) {
            if (Intrinsics.areEqual(viewNode2.getBounds(), viewNode.getBounds())) {
                str = null;
            }
            arrayList.add(a(viewNode2, c0193j8));
        }
        return viewNode.copy((32763 & 1) != 0 ? viewNode.id : null, (32763 & 2) != 0 ? viewNode.name : null, (32763 & 4) != 0 ? viewNode.parent : null, (32763 & 8) != 0 ? viewNode.bounds : null, (32763 & 16) != 0 ? viewNode.posZ : 0.0f, (32763 & 32) != 0 ? viewNode.isVisible : false, (32763 & 64) != 0 ? viewNode.childOrder : 0, (32763 & 128) != 0 ? viewNode.viewAlpha : 0.0f, (32763 & 256) != 0 ? viewNode.background : null, (32763 & Currencies.OMR) != 0 ? viewNode.bitmap : str, (32763 & 1024) != 0 ? viewNode.children : CollectionsKt.toMutableList(arrayList), (32763 & 2048) != 0 ? viewNode.nodeType : null, (32763 & 4096) != 0 ? viewNode.isClickable : false, (32763 & 8192) != 0 ? viewNode.isEmptyOverlay : false, (32763 & 16384) != 0 ? viewNode.excludeFromGestureRecognition : false);
    }

    @Override // com.contentsquare.android.sdk.AbstractC0100a5
    @NotNull
    public final Logger a() {
        return this.n;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, InterfaceC0153f8 interfaceC0153f8, Continuation<? super Unit> continuation) {
        b bVar;
        Bitmap bitmap;
        Object objWithContext;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.e = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.e;
        if (i2 != 0) {
            if (i2 == 1) {
                Bitmap bitmap2 = bVar.b;
                Q7 q7 = bVar.a;
                ResultKt.throwOnFailure(obj);
                bitmap = bitmap2;
                this = q7;
                objWithContext = obj;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        this.n.d("creating screen graph");
        bitmap = this.i.c;
        if (bitmap == null) {
            throw new IllegalStateException("Can not generate screen preview!");
        }
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            str = "";
        }
        d dVar = new d(arrayList);
        bVar.a = this;
        bVar.b = bitmap;
        bVar.e = 1;
        objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new R7(this, interfaceC0153f8, dVar, str, null), bVar);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        U4 u4 = (U4) objWithContext;
        if (u4 == null) {
            throw new IllegalStateException("Can not generate screen graph!");
        }
        this.m.clear();
        C0109b4 c0109b4 = this.i;
        c0109b4.c = null;
        c0109b4.d = 0;
        c0109b4.a = 0;
        c0109b4.b = 0;
        C0108b3 c0108b3 = this.j;
        c0108b3.a = null;
        c0108b3.b = 0;
        c0108b3.c = 0;
        c0108b3.d = 0;
        this.n.d("sending screen graph");
        MainCoroutineDispatcher main = Dispatchers.getMain();
        c cVar = this.new c(u4, bitmap, null);
        bVar.a = null;
        bVar.b = null;
        bVar.e = 2;
        if (BuildersKt.withContext(main, cVar, bVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public static ViewNode a(ViewNode viewNode, int i, int i2) {
        Rect rect = new Rect(viewNode.getBounds());
        rect.offset(i, i2);
        List<ViewNode> children = viewNode.getChildren();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(children, 10));
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            arrayList.add(a((ViewNode) it.next(), i, i2));
        }
        return viewNode.copy((32763 & 1) != 0 ? viewNode.id : null, (32763 & 2) != 0 ? viewNode.name : null, (32763 & 4) != 0 ? viewNode.parent : null, (32763 & 8) != 0 ? viewNode.bounds : rect, (32763 & 16) != 0 ? viewNode.posZ : 0.0f, (32763 & 32) != 0 ? viewNode.isVisible : false, (32763 & 64) != 0 ? viewNode.childOrder : 0, (32763 & 128) != 0 ? viewNode.viewAlpha : 0.0f, (32763 & 256) != 0 ? viewNode.background : null, (32763 & Currencies.OMR) != 0 ? viewNode.bitmap : null, (32763 & 1024) != 0 ? viewNode.children : CollectionsKt.toMutableList(arrayList), (32763 & 2048) != 0 ? viewNode.nodeType : null, (32763 & 4096) != 0 ? viewNode.isClickable : false, (32763 & 8192) != 0 ? viewNode.isEmptyOverlay : false, (32763 & 16384) != 0 ? viewNode.excludeFromGestureRecognition : false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.contentsquare.android.sdk.Q7, com.contentsquare.android.sdk.a5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.contentsquare.android.sdk.f8] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v6, types: [com.contentsquare.android.sdk.f8] */
    /* JADX WARN: Type inference failed for: r10v7, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.contentsquare.android.sdk.d6$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.contentsquare.android.sdk.Q7] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.contentsquare.android.sdk.d6$a] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Nullable
    public final Object a(@NotNull AbstractC0131d6.a aVar, @NotNull Continuation<? super Unit> continuation) {
        e eVar;
        ?? r5;
        ?? r7;
        ViewGroup viewGroup;
        ?? r10;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i = eVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.f = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = eVar.f;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ViewGroup viewGroupB = b();
                if (viewGroupB != null) {
                    C0173h8 c0173h8 = new C0173h8(new S3(), this.g.a);
                    eVar.a = this;
                    eVar.b = aVar;
                    eVar.c = viewGroupB;
                    eVar.f = 1;
                    Object objA = c0173h8.a(eVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r5 = this;
                    r7 = aVar;
                    viewGroup = viewGroupB;
                    obj = objA;
                }
                return Unit.INSTANCE;
            }
            if (i2 == 1) {
                ViewGroup viewGroup2 = eVar.c;
                AbstractC0131d6.a aVar2 = (AbstractC0131d6.a) eVar.b;
                Q7 q7 = (Q7) eVar.a;
                ResultKt.throwOnFailure(obj);
                r7 = aVar2;
                r5 = q7;
                viewGroup = viewGroup2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC0153f8 interfaceC0153f8 = (InterfaceC0153f8) eVar.b;
                ViewGroup viewGroup3 = (ViewGroup) eVar.a;
                ResultKt.throwOnFailure(obj);
                r10 = interfaceC0153f8;
                aVar = viewGroup3;
            }
            this = r10.a(aVar);
            this.recycle();
            return Unit.INSTANCE;
            InterfaceC0153f8 interfaceC0153f9 = (InterfaceC0153f8) obj;
            CoroutineDispatcher coroutineDispatcher = r5.l;
            f fVar = new f(viewGroup, r7, interfaceC0153f9, null);
            eVar.a = viewGroup;
            eVar.b = interfaceC0153f9;
            eVar.c = null;
            eVar.f = 2;
            r10 = interfaceC0153f9;
            aVar = viewGroup;
            if (BuildersKt.withContext(coroutineDispatcher, fVar, eVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this = r10.a(aVar);
            this.recycle();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.a(aVar).recycle();
            throw th;
        }
    }
}
