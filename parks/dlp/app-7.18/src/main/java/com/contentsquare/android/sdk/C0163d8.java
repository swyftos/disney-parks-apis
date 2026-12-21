package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.ExtensionsKt;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.d8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nVerticalScrollViewScreenRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalScrollViewScreenRecorder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/VerticalScrollViewScreenRecorder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,251:1\n1#2:252\n*E\n"})
public final class C0163d8 extends AbstractC0130a5<AbstractC0161d6.e> {

    @NotNull
    public final X2 e;

    @NotNull
    public final K1 f;

    @NotNull
    public final H7 g;

    @NotNull
    public final C0173e8 h;

    @NotNull
    public final N0 i;

    @NotNull
    public final C0230k5 j;

    @NotNull
    public final P4<J> k;

    @NotNull
    public final Function2<View, InterfaceC0183f8, AbstractC0149c4> l;

    @NotNull
    public final Logger m;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.d8$a */
    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalScrollViewScreenRecorder", f = "VerticalScrollViewScreenRecorder.kt", i = {0, 0, 0}, l = {69}, m = "runRecorder", n = {"this", CoreConstants.CONTEXT_SCOPE_VALUE, "root"}, s = {"L$0", "L$1", "L$2"})
    public static final class a extends ContinuationImpl {
        public C0163d8 a;
        public AbstractC0161d6.e b;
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
            return C0163d8.this.a((AbstractC0161d6.e) null, (Continuation<? super Unit>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0163d8(@NotNull MutableStateFlow mutableStateFlow, @NotNull X2 x2, @NotNull K1 k1, @NotNull H7 h7, @NotNull C0173e8 c0173e8, @NotNull Z0 z0, @NotNull InterfaceC0336v2 interfaceC0336v2, @NotNull C0230k5 c0230k5, @NotNull Z7 z7, @NotNull C0334v0 c0334v0) {
        super(mutableStateFlow, interfaceC0336v2);
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(x2, "pauseStateGetter");
        Intrinsics.checkNotNullParameter(k1, "externalViewsProcessor");
        Intrinsics.checkNotNullParameter(h7, "treeTraverser");
        Intrinsics.checkNotNullParameter(c0173e8, "viewBitmapProviderFactory");
        Intrinsics.checkNotNullParameter(z0, "callback");
        Intrinsics.checkNotNullParameter(interfaceC0336v2, "glassPane");
        Intrinsics.checkNotNullParameter(c0230k5, "screenWiseGraphHelper");
        Intrinsics.checkNotNullParameter(z7, "screenAppendStrategy");
        Intrinsics.checkNotNullParameter(c0334v0, "composeScreenGraphGenerator");
        this.e = x2;
        this.f = k1;
        this.g = h7;
        this.h = c0173e8;
        this.i = z0;
        this.j = c0230k5;
        this.k = z7;
        this.l = c0334v0;
        this.m = new Logger("VerticalScrollViewScreenRecorder");
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final void a(AbstractC0161d6 abstractC0161d6) {
        AbstractC0161d6.e eVar = (AbstractC0161d6.e) abstractC0161d6;
        Intrinsics.checkNotNullParameter(eVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        if (Intrinsics.areEqual(this.c, eVar.a)) {
            return;
        }
        this.d = null;
        this.c = eVar.a;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final boolean b(AbstractC0161d6 abstractC0161d6) {
        AbstractC0161d6.e eVar = (AbstractC0161d6.e) abstractC0161d6;
        Intrinsics.checkNotNullParameter(eVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        return eVar.d == 0;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final void e() {
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    public final /* bridge */ /* synthetic */ Object b(AbstractC0161d6 abstractC0161d6, Continuation continuation) {
        return a((AbstractC0161d6.e) abstractC0161d6, (Continuation<? super Unit>) continuation);
    }

    @Override // com.contentsquare.android.sdk.AbstractC0130a5
    @NotNull
    public final Logger a() {
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @VisibleForTesting
    public final void a(@NotNull ViewGroup viewGroup, @Nullable String str, @NotNull AbstractC0161d6.e eVar, @NotNull InterfaceC0183f8 interfaceC0183f8) throws JSONException {
        boolean z;
        int i;
        Object obj;
        int childCount;
        JSONObject jSONObject;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(viewGroup, "root");
        Intrinsics.checkNotNullParameter(eVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(interfaceC0183f8, "result");
        Bitmap bitmap = this.d;
        Intrinsics.checkNotNullParameter(viewGroup, "root");
        Intrinsics.checkNotNullParameter(eVar, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(interfaceC0183f8, "result");
        Bitmap bitmapA = interfaceC0183f8.a((View) viewGroup);
        if (eVar.f instanceof AbstractC0348w5.b) {
            int i2 = eVar.e;
            if (i2 != 1) {
                P4<J> p4 = this.k;
                Rect rect = eVar.c;
                int i3 = eVar.b.y;
                int i4 = eVar.d;
                bitmapA = p4.a(bitmap, bitmapA, new J(rect, i3, i2, i4 == 0, i2 == i4 + 1));
            }
            this.d = bitmapA;
            if (this.e.a.a.get()) {
                this.a.tryEmit(Z4.d.a);
            } else {
                this.a.tryEmit(new Z4.e(eVar.d, eVar.e));
            }
            if (eVar.e == eVar.d + 1) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C0143b8 c0143b8 = new C0143b8(eVar, objectRef);
                String strC = c();
                U4 u4A = this.g.a(viewGroup, ((C0227k2) this.b).f, this.f, interfaceC0183f8, new W4(viewGroup, false), this.l, c0143b8);
                u4A.a = str;
                Intrinsics.checkNotNullParameter(strC, "<set-?>");
                u4A.b = strC;
                Bitmap bitmap2 = this.d;
                if (bitmap2 == null) {
                    throw new IllegalStateException("Merged screenshot missing");
                }
                C0203h8.a aVar = new C0203h8.a(bitmap2, true);
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                View viewA = eVar.f.a();
                ViewGroup viewGroup2 = viewA instanceof ViewGroup ? (ViewGroup) viewA : null;
                if (viewGroup2 == null) {
                    viewGroup2 = viewGroup;
                }
                C0153c8 c0153c8 = new C0153c8(eVar, objectRef2);
                String strC2 = c();
                U4 u4A2 = this.g.a(viewGroup2, ((C0227k2) this.b).f, this.f, aVar, new W4(viewGroup2, false), this.l, c0153c8);
                u4A2.a = str;
                Intrinsics.checkNotNullParameter(strC2, "<set-?>");
                u4A2.b = strC2;
                if (objectRef.element == null) {
                    View viewA2 = eVar.f.a();
                    ViewGroup viewGroup3 = viewA2 instanceof ViewGroup ? (ViewGroup) viewA2 : null;
                    if (viewGroup3 != null && (childCount = viewGroup3.getChildCount()) != 0) {
                        if (childCount == 1) {
                            View childAt = viewGroup3.getChildAt(0);
                            G2 g2 = u4A2.d.size() == 1 ? u4A2.d.get(0) : null;
                            if ((childAt instanceof ViewGroup) || g2 == null || (jSONObject = g2.b) == null || !jSONObject.has("fullpath")) {
                                throw new IllegalStateException("Invalid single child snapshot");
                            }
                            this.j.getClass();
                            Intrinsics.checkNotNullParameter(u4A, "fullScreenGraph");
                            Intrinsics.checkNotNullParameter(g2, "replacement");
                            String stringOrNull = ExtensionsKt.getStringOrNull(g2.b, "fullpath");
                            if (stringOrNull != null) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.addAll(u4A.d);
                                boolean z2 = false;
                                while (!arrayList2.isEmpty() && !z2) {
                                    G2 g3 = (G2) arrayList2.remove(0);
                                    List<G2> list = g3.c;
                                    if (list != null) {
                                        for (G2 g4 : list) {
                                            if (Intrinsics.areEqual(stringOrNull, ExtensionsKt.getStringOrNull(g4.b, "fullpath"))) {
                                                List<G2> list2 = g3.c;
                                                if (list2 != null) {
                                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                                    for (G2 g5 : list2) {
                                                        if (Intrinsics.areEqual(g5, g4)) {
                                                            g5 = g2;
                                                        }
                                                        arrayList.add(g5);
                                                    }
                                                } else {
                                                    arrayList = null;
                                                }
                                                g3.c = arrayList;
                                                z2 = true;
                                            }
                                            arrayList2.add(g4);
                                        }
                                    }
                                }
                            }
                            a(u4A, bitmap2);
                            return;
                        }
                        throw new IllegalStateException("Invalid scroll container content");
                    }
                } else if (this.d != null && objectRef2.element != null) {
                    C0230k5 c0230k5 = this.j;
                    Rect rect2 = eVar.c;
                    int i5 = eVar.b.y;
                    int i6 = eVar.e;
                    int i7 = eVar.d;
                    if (i7 == 0) {
                        i = 1;
                        z = true;
                    } else {
                        z = false;
                        i = 1;
                    }
                    J j = new J(rect2, i5, i6, z, i6 == i7 + i ? i : 0);
                    Rect rect3 = new Rect();
                    viewGroup.getGlobalVisibleRect(rect3);
                    Unit unit = Unit.INSTANCE;
                    Bitmap bitmap3 = this.d;
                    Intrinsics.checkNotNull(bitmap3);
                    Object obj2 = objectRef2.element;
                    Intrinsics.checkNotNull(obj2);
                    c0230k5.a(j, rect3, bitmap3, (G2) obj2);
                    Object obj3 = objectRef.element;
                    Intrinsics.checkNotNull(obj3);
                    Object obj4 = objectRef2.element;
                    Intrinsics.checkNotNull(obj4);
                    ((G2) obj3).c = ((G2) obj4).c;
                    C0230k5 c0230k6 = this.j;
                    Object obj5 = objectRef.element;
                    Intrinsics.checkNotNull(obj5);
                    G2 g6 = (G2) obj5;
                    c0230k6.getClass();
                    Intrinsics.checkNotNullParameter(g6, "containerViewJson");
                    List<G2> list3 = g6.c;
                    if (list3 != null) {
                        Iterator<T> it = list3.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                G2 g7 = (G2) next;
                                int i8 = g7.f.getInt("height") + g7.f.getInt("y");
                                do {
                                    Object next2 = it.next();
                                    G2 g8 = (G2) next2;
                                    int i9 = g8.f.getInt("height") + g8.f.getInt("y");
                                    if (i8 < i9) {
                                        next = next2;
                                        i8 = i9;
                                    }
                                } while (it.hasNext());
                            }
                            obj = next;
                        } else {
                            obj = null;
                        }
                        G2 g9 = (G2) obj;
                        if (g9 != null) {
                            g6.f.put("height", (g9.f.getInt("height") + g9.f.getInt("y")) - g6.f.getInt("y"));
                        }
                    }
                } else {
                    throw new IllegalStateException("Invalid snapshot");
                }
                a(u4A, bitmap2);
                return;
            }
            return;
        }
        throw new IllegalStateException(("SnapshotConfig not supported: " + eVar.f).toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull AbstractC0161d6.e eVar, @NotNull Continuation<? super Unit> continuation) {
        a aVar;
        C0163d8 c0163d8;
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
                    C0203h8 c0203h8 = new C0203h8(new S3(), this.h.a);
                    aVar.a = this;
                    aVar.b = eVar;
                    aVar.c = viewGroupB;
                    aVar.f = 1;
                    Object objA = c0203h8.a(aVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c0163d8 = this;
                    viewGroup = viewGroupB;
                    obj = objA;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            viewGroup = aVar.c;
            eVar = aVar.b;
            c0163d8 = aVar.a;
            ResultKt.throwOnFailure(obj);
            c0163d8.a(viewGroup, c0163d8.d(), eVar, interfaceC0183f8);
            return Unit.INSTANCE;
        } finally {
            interfaceC0183f8.a((View) viewGroup).recycle();
        }
        interfaceC0183f8 = (InterfaceC0183f8) obj;
    }

    public final void a(U4 u4, Bitmap bitmap) {
        String strEncodeToString = "";
        if (this.f.b()) {
            C0203h8.a aVar = new C0203h8.a(bitmap, false);
            K1 k1 = this.f;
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
            k1.a(u4, strEncodeToString, aVar, this.i, this.a);
            return;
        }
        this.a.tryEmit(Z4.g.a);
        N0 n0 = this.i;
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
