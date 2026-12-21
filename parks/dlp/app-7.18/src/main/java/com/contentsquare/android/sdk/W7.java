package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.VisibleForTesting;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.api.bridge.flutter.ExternalViewGraphListener;
import com.contentsquare.android.core.features.logging.Logger;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nVerticalComposeScrollRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalComposeScrollRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeScrollRecorder\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,277:1\n215#2,2:278\n1#3:280\n1#3:291\n1603#4,9:281\n1855#4:290\n1856#4:292\n1612#4:293\n*S KotlinDebug\n*F\n+ 1 VerticalComposeScrollRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalComposeScrollRecorder\n*L\n114#1:278,2\n248#1:291\n248#1:281,9\n248#1:290\n248#1:292\n248#1:293\n*E\n"})
public final class W7 extends AbstractC0130a5<AbstractC0161d6.b> {

    @NotNull
    public final K1 e;

    @NotNull
    public final H7 f;

    @NotNull
    public final C0173e8 g;

    @NotNull
    public final N0 h;

    @NotNull
    public final C0334v0 i;

    @NotNull
    public final C0230k5 j;

    @NotNull
    public final P4<J> k;

    @NotNull
    public final Logger l;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeScrollRecorder", f = "VerticalComposeScrollRecorder.kt", i = {0, 0, 0}, l = {64}, m = "runRecorder", n = {"this", CoreConstants.CONTEXT_SCOPE_VALUE, "root"}, s = {"L$0", "L$1", "L$2"})
    public static final class a extends ContinuationImpl {
        public W7 a;
        public AbstractC0161d6.b b;
        public ViewGroup c;
        public /* synthetic */ Object d;
        public int f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return W7.this.a((AbstractC0161d6.b) null, (Continuation<? super Unit>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7(@NotNull MutableStateFlow mutableStateFlow, @NotNull K1 k1, @NotNull H7 h7, @NotNull C0173e8 c0173e8, @NotNull Z0 z0, @NotNull InterfaceC0336v2 interfaceC0336v2, @NotNull C0334v0 c0334v0, @NotNull C0230k5 c0230k5, @NotNull Z7 z7) {
        super(mutableStateFlow, interfaceC0336v2);
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(k1, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(h7, "treeTraverser");
        Intrinsics.checkNotNullParameter(c0173e8, "viewBitmapProviderFactory");
        Intrinsics.checkNotNullParameter(z0, "callback");
        Intrinsics.checkNotNullParameter(interfaceC0336v2, "glassPane");
        Intrinsics.checkNotNullParameter(c0334v0, "composeJsonViewProcessor");
        Intrinsics.checkNotNullParameter(c0230k5, "screenWiseGraphHelper");
        Intrinsics.checkNotNullParameter(z7, "screenAppendStrategy");
        this.e = k1;
        this.f = h7;
        this.g = c0173e8;
        this.h = z0;
        this.i = c0334v0;
        this.j = c0230k5;
        this.k = z7;
        this.l = new Logger("VerticalComposeScrollRecorder");
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final void a(AbstractC0161d6 abstractC0161d6) {
        AbstractC0161d6.b bVar = (AbstractC0161d6.b) abstractC0161d6;
        Intrinsics.checkNotNullParameter(bVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        if (Intrinsics.areEqual(this.c, bVar.a)) {
            return;
        }
        this.d = null;
        this.c = bVar.a;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final boolean b(AbstractC0161d6 abstractC0161d6) {
        AbstractC0161d6.b bVar = (AbstractC0161d6.b) abstractC0161d6;
        Intrinsics.checkNotNullParameter(bVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        return bVar.b == 0;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final void e() {
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final /* bridge */ /* synthetic */ Object b(AbstractC0161d6 abstractC0161d6, Continuation continuation) {
        return a((AbstractC0161d6.b) abstractC0161d6, (Continuation<? super Unit>) continuation);
    }

    public static G2 a(List list, String str) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                G2 g2A = (G2) it.next();
                if (!Intrinsics.areEqual(g2A.a, str)) {
                    g2A = a(g2A.c, str);
                }
                if (g2A != null) {
                    return g2A;
                }
            }
        }
        return null;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    @NotNull
    public final Logger a() {
        return this.l;
    }

    @VisibleForTesting
    @Nullable
    public static G2 a(@NotNull ArrayList arrayList, @NotNull AbstractC0161d6.b bVar) {
        Intrinsics.checkNotNullParameter(arrayList, "androidComposeViewJsonList");
        Intrinsics.checkNotNullParameter(bVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<G2> list = ((G2) it.next()).c;
            G2 g2 = list != null ? list.get(0) : null;
            if (g2 != null) {
                arrayList2.add(g2);
            }
        }
        return a(arrayList2, bVar.c.getContainerId());
    }

    @VisibleForTesting
    public final void a(@NotNull ViewGroup viewGroup, @Nullable String str, @NotNull AbstractC0161d6.b bVar, @NotNull InterfaceC0183f8 interfaceC0183f8) throws JSONException {
        Intrinsics.checkNotNullParameter(viewGroup, "root");
        Intrinsics.checkNotNullParameter(bVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(interfaceC0183f8, "result");
        Bitmap bitmap = this.d;
        Intrinsics.checkNotNullParameter(viewGroup, "root");
        Intrinsics.checkNotNullParameter(bVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(interfaceC0183f8, "result");
        Bitmap bitmapA = interfaceC0183f8.a((View) viewGroup);
        if (bVar.c.getNumberOfPages() != 1) {
            bitmapA = this.k.a(bitmap, bitmapA, new J(bVar.c.getScrollabeRect(), bVar.c.getInitialOffset(), bVar.c.getNumberOfPages(), bVar.b == 0, bVar.c.getNumberOfPages() == bVar.b + 1));
        }
        this.d = bitmapA;
        if (bVar.c.getNumberOfPages() == bVar.b + 1) {
            if (str == null) {
                throw new IllegalStateException("Screen url is null!");
            }
            Intrinsics.checkNotNullParameter(viewGroup, "root");
            Intrinsics.checkNotNullParameter(str, "screenUrl");
            Intrinsics.checkNotNullParameter(interfaceC0183f8, "result");
            Intrinsics.checkNotNullParameter(bVar, CoreConstants.CONTEXT_SCOPE_VALUE);
            ArrayList arrayList = new ArrayList();
            U7 u7 = new U7(arrayList);
            String strC = c();
            U4 u4A = this.f.a(viewGroup, ((C0227k2) this.b).f, this.e, interfaceC0183f8, new W4(viewGroup, false), this.i, u7);
            u4A.a = str;
            Intrinsics.checkNotNullParameter(strC, "<set-?>");
            u4A.b = strC;
            G2 g2A = a(arrayList, bVar);
            K1 k1 = this.e;
            k1.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(k1.e);
            for (Map.Entry<View, K1.b> entry : k1.f.entrySet()) {
                View key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                linkedHashMap.put(key, entry.getValue().a);
            }
            Intrinsics.checkNotNullParameter(u4A, "screenGraph");
            Intrinsics.checkNotNullParameter(linkedHashMap, "externalJsonViewsMap");
            Bitmap bitmap2 = this.d;
            if (bitmap2 == null) {
                throw new IllegalStateException("Merged screenshot is null!");
            }
            C0203h8.a aVar = new C0203h8.a(bitmap2, true);
            Intrinsics.checkNotNullParameter(viewGroup, "root");
            Intrinsics.checkNotNullParameter(str, "screenUrl");
            Intrinsics.checkNotNullParameter(aVar, "resultFullScreen");
            Intrinsics.checkNotNullParameter(bVar, CoreConstants.CONTEXT_SCOPE_VALUE);
            ArrayList arrayList2 = new ArrayList();
            V7 v7 = new V7(arrayList2);
            String strC2 = c();
            U4 u4A2 = this.f.a(viewGroup, ((C0227k2) this.b).f, this.e, aVar, new W4(viewGroup, false), this.i, v7);
            u4A2.a = str;
            Intrinsics.checkNotNullParameter(strC2, "<set-?>");
            u4A2.b = strC2;
            G2 g2A2 = a(arrayList2, bVar);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                K1 k2 = this.e;
                View view = (View) entry2.getKey();
                G2 g2 = (G2) entry2.getValue();
                k2.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(g2, "jsonView");
                if (view instanceof WebView) {
                    k2.e.put((WebView) view, g2);
                } else {
                    ExternalViewGraphListener externalViewGraphListener = K1.g.get(view);
                    if (externalViewGraphListener != null) {
                        k2.f.put(view, new K1.b(g2, externalViewGraphListener));
                    }
                }
            }
            if (g2A == null) {
                a(u4A, bitmap2);
                return;
            }
            if (this.d == null || g2A2 == null) {
                throw new IllegalStateException("Invalid snapshot");
            }
            C0230k5 c0230k5 = this.j;
            J j = new J(bVar.c.getScrollabeRect(), bVar.c.getInitialOffset(), bVar.c.getNumberOfPages(), bVar.b == 0, bVar.c.getNumberOfPages() == bVar.b + 1);
            Rect rect = new Rect();
            viewGroup.getGlobalVisibleRect(rect);
            Unit unit = Unit.INSTANCE;
            c0230k5.a(j, rect, bitmap2, g2A2);
            g2A.c = g2A2.c;
            a(u4A, bitmap2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull AbstractC0161d6.b bVar, @NotNull Continuation<? super Unit> continuation) {
        a aVar;
        W7 w7;
        ViewGroup viewGroup;
        InterfaceC0183f8 interfaceC0183f8;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.f = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.f;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ViewGroup viewGroupB = b();
                if (viewGroupB != null) {
                    C0203h8 c0203h8 = new C0203h8(new S3(), this.g.a);
                    aVar.a = this;
                    aVar.b = bVar;
                    aVar.c = viewGroupB;
                    aVar.f = 1;
                    Object objA = c0203h8.a(aVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    w7 = this;
                    viewGroup = viewGroupB;
                    obj = objA;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            viewGroup = aVar.c;
            bVar = aVar.b;
            w7 = aVar.a;
            ResultKt.throwOnFailure(obj);
            w7.a(viewGroup, w7.d(), bVar, interfaceC0183f8);
            return Unit.INSTANCE;
        } finally {
            interfaceC0183f8.a((View) viewGroup).recycle();
        }
        interfaceC0183f8 = (InterfaceC0183f8) obj;
    }

    public final void a(U4 u4, Bitmap bitmap) {
        String strEncodeToString = "";
        if (this.e.b()) {
            C0203h8.a aVar = new C0203h8.a(bitmap, false);
            K1 k1 = this.e;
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
            k1.a(u4, strEncodeToString, aVar, this.h, this.a);
            return;
        }
        this.a.tryEmit(Z4.g.a);
        N0 n0 = this.h;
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
        n0.a(u4, strEncodeToString, false);
    }
}
