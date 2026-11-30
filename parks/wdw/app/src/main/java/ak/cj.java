package ak;

import android.graphics.Point;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nAndroidViewToViewLightConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewToViewLightConverter.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/AndroidViewToViewLightConverter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,402:1\n1855#2,2:403\n1549#2:405\n1620#2,3:406\n1855#2,2:409\n1855#2,2:414\n260#3:411\n179#4,2:412\n*S KotlinDebug\n*F\n+ 1 AndroidViewToViewLightConverter.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/AndroidViewToViewLightConverter\n*L\n198#1:403,2\n217#1:405\n217#1:406,3\n220#1:409,2\n181#1:414,2\n309#1:411\n346#1:412,2\n*E\n"})
public final class cj {

    @NotNull
    public final gj.t a;

    @Nullable
    public final ui.a b;

    @Nullable
    public final mk c;

    @NotNull
    public final bj d;

    @NotNull
    public final j e;

    @NotNull
    public final int[] f;

    @NotNull
    public final s8 g;

    @NotNull
    public final le h;
    public boolean i;

    public cj(@NotNull gj.t tVar, @Nullable ui.a aVar, @Nullable mk mkVar, @NotNull bj bjVar, @NotNull j jVar) {
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(bjVar, "viewCache");
        Intrinsics.checkNotNullParameter(jVar, "viewMaskingTagger");
        this.a = tVar;
        this.b = aVar;
        this.c = mkVar;
        this.d = bjVar;
        this.e = jVar;
        this.f = new int[2];
        this.g = new s8();
        this.h = new le(new ze());
    }

    @NotNull
    public static yi.c c(@NotNull ArrayList arrayList, @NotNull Point point) {
        Intrinsics.checkNotNullParameter(arrayList, "rootViewLights");
        Intrinsics.checkNotNullParameter(point, "screenDimensions");
        yi.c cVarC = yi.c.INSTANCE.c();
        cVarC.c0("root");
        cVarC.S("ScreenRoot");
        cVarC.p0(1.0f);
        cVarC.V(0.0f);
        cVarC.r0(1.0f);
        cVarC.o0(false);
        cVarC.e0(Boolean.FALSE);
        cVarC.s0(true);
        cVarC.U(true);
        cVarC.u0(point.x);
        cVarC.Z(point.y);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((yi.c) it.next()).getIncrementalPath());
        }
        cVarC.l0(System.identityHashCode(CollectionsKt.joinToString$default(arrayList2, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, oi.l, 31, (Object) null)));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            yi.c cVar = (yi.c) it2.next();
            cVar.i0(cVarC.getRecordingId());
            cVarC.h().add(cVar);
        }
        return cVarC;
    }

    public static final void e(List<yi.c> list) {
        for (yi.c cVar : list) {
            cVar.e0(Boolean.TRUE);
            cVar.f0("InstanceOrType");
            e(cVar.h());
        }
    }

    public static void f(@NotNull yi.c cVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(cVar, "root");
        cVar.j0(cVar.getPosX() + i);
        cVar.k0(cVar.getPosY() + i2);
        cVar.g0(cVar.getOriginalPosX() + i);
        cVar.h0(cVar.getOriginalPosY() + i2);
        Iterator<T> it = cVar.h().iterator();
        while (it.hasNext()) {
            f((yi.c) it.next(), i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ce  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final yi.c a(int i, int i2, int i3, int i4, View view, int i5, int i10) {
        boolean z;
        int posX;
        int posY;
        int width;
        int height;
        Object next;
        boolean z2;
        int iIntValue;
        yi.c cVarC = yi.c.INSTANCE.c();
        cVarC.l0(this.a.b(view));
        cVarC.t0(Reflection.getOrCreateKotlinClass(WebView.class).isInstance(view));
        cVarC.b0(Reflection.getOrCreateKotlinClass(ImageView.class).isInstance(view));
        if (this.i) {
            cVarC.S(view.getClass().getSimpleName());
            le leVar = this.h;
            leVar.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            StringBuilder sb = new StringBuilder();
            leVar.c(view, sb, false);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "data.toString()");
            cVarC.c0(string);
        }
        cVarC.T(view.isClickable() || view.isLongClickable());
        cVarC.m0(new di(view, cVarC, this.d));
        s8.a aVarA = this.g.a(i5, i10, view.getWidth(), view.getHeight(), i, i2, i3, i4);
        Intrinsics.checkNotNullExpressionValue(aVarA, "rectangleMaths.clip(\n   … clippingHeight\n        )");
        cVarC.j0(aVarA.a.left);
        cVarC.k0(aVarA.a.top);
        cVarC.u0(aVarA.a.width());
        cVarC.Z(aVarA.a.height());
        cVarC.V(aVarA.b);
        cVarC.g0(i5);
        cVarC.h0(i10);
        mk mkVar = this.c;
        if (mkVar != null) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (ck.a(view)) {
                long jB = mkVar.a.b(view);
                if (!mkVar.c.containsKey(Long.valueOf(jB))) {
                    mkVar.c.put(Long.valueOf(jB), new WeakReference(view));
                }
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        cVarC.s0(view.getVisibility() == 0);
        cVarC.p0(view.getAlpha());
        cVarC.P(z);
        boolean z3 = view instanceof ViewGroup;
        if (z3) {
            cVarC.U(((ViewGroup) view).getClipChildren());
        }
        j jVar = this.e;
        jVar.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Boolean boolValueOf = jVar.a.b.get(view);
        if (boolValueOf == null) {
            Set<yj.a> set = jVar.a.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (((yj.a) obj).a.isInstance(view)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                boolValueOf = null;
            } else {
                if (arrayList.isEmpty()) {
                    z2 = false;
                    break;
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (((yj.a) it.next()).b) {
                        z2 = true;
                        break;
                    }
                }
                boolValueOf = Boolean.valueOf(z2);
            }
            if (boolValueOf == null) {
                HashMap map = jVar.a.d;
                String name = view.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "view.javaClass.name");
                if (StringsKt.contains$default(name, "ListMenuItemView", false, 2, (Object) null)) {
                    try {
                        Field declaredField = view.getClass().getDeclaredField("mItemData");
                        declaredField.setAccessible(true);
                        Object obj2 = declaredField.get(view);
                        Object objInvoke = obj2.getClass().getMethod("getItemId", null).invoke(obj2, null);
                        Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = -1;
                        }
                    } catch (Exception unused) {
                    }
                } else {
                    iIntValue = -1;
                }
                boolValueOf = (Boolean) map.get(Integer.valueOf(iIntValue));
            }
        }
        cVarC.e0(boolValueOf);
        ui.a aVar = this.b;
        if (aVar != null && aVar.b(view) && z3) {
            ViewGroup viewGroup = (ViewGroup) view;
            ui.a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.c(viewGroup, cVarC, this.i);
                Iterator it2 = androidx.core.view.x0.a(viewGroup).iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!aVar2.g((View) next));
                ViewGroup viewGroup2 = next instanceof ViewGroup ? (ViewGroup) next : null;
                if (viewGroup2 != null) {
                    d(viewGroup2, i, i2, i3, i4, cVarC);
                    if (cVarC.h().size() == 2) {
                        cVarC.h().get(1).o0(true);
                    }
                }
            }
        } else if (z3) {
            ViewGroup viewGroup3 = (ViewGroup) view;
            if (viewGroup3.getClipChildren()) {
                posX = cVarC.getPosX();
                posY = cVarC.getPosY();
                width = cVarC.getWidth();
                height = cVarC.getHeight();
            } else {
                posX = i;
                posY = i2;
                width = i3;
                height = i4;
            }
            int childCount = viewGroup3.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup3.getChildAt(i11);
                Intrinsics.checkNotNullExpressionValue(childAt, "child");
                d(childAt, posX, posY, width, height, cVarC);
            }
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            cVarC.n0(textView.getText());
            cVarC.Y(textView.getError());
            cVarC.a0(textView.getHint());
            Editable editableText = textView.getEditableText();
            cVarC.W(editableText != null ? editableText.toString() : null);
        }
        return cVarC;
    }

    @NotNull
    public final yi.c b(@NotNull View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.i = zi.c.a(pi.a.INSTANCE.a(), "snapshot_capture_SR");
        view.getLocationInWindow(this.f);
        int[] iArr = this.f;
        int i = iArr[0];
        int i2 = iArr[1];
        int width = view.getWidth() + i;
        int height = view.getHeight() + this.f[1];
        int[] iArr2 = this.f;
        yi.c cVarA = a(i, i2, width, height, view, iArr2[0], iArr2[1]);
        if (z) {
            e(cVarA.h());
        }
        return cVarA;
    }

    public final void d(View view, int i, int i2, int i3, int i4, yi.c cVar) {
        view.getLocationInWindow(this.f);
        if (view.getVisibility() == 0) {
            s8 s8Var = this.g;
            int[] iArr = this.f;
            int i5 = iArr[0];
            int i10 = iArr[1];
            int width = view.getWidth();
            int height = view.getHeight();
            s8Var.getClass();
            if (width + i5 <= i || height + i10 <= i2 || i5 >= i + i3 || i10 >= i2 + i4) {
                return;
            }
            int[] iArr2 = this.f;
            yi.c cVarA = a(i, i2, i3, i4, view, iArr2[0], iArr2[1]);
            cVarA.i0(cVar.getRecordingId());
            cVarA.d0(cVar.h().size());
            cVar.h().add(cVarA);
        }
    }
}
