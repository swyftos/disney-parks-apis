package z1;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.collection.b1;
import androidx.collection.k0;
import androidx.collection.q0;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.AccessibilityAction;
import p004d3.a0;
import p004d3.y;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010#\u001a\u00020\u00132\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 ¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b'\u0010&J\u001f\u0010*\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b,\u0010&J\u0017\u0010-\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b-\u0010&J\u000f\u0010.\u001a\u00020\u0013H\u0000¢\u0006\u0004\b.\u0010/R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010:R\u0016\u0010=\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010<R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010?R\u0016\u0010C\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010BR\u0016\u0010F\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010E¨\u0006G"}, d2 = {"Lz1/b;", "Lz1/m;", "Ld3/s;", "Ld2/h;", "Lz1/u;", "platformAutofillManager", "Ld3/y;", "semanticsOwner", "Landroid/view/View;", "view", "Le3/b;", "rectManager", "", "packageName", "<init>", "(Lz1/u;Ld3/y;Landroid/view/View;Le3/b;Ljava/lang/String;)V", "Landroidx/compose/ui/focus/o;", "previous", "current", "", "a", "(Landroidx/compose/ui/focus/o;Landroidx/compose/ui/focus/o;)V", "Ld3/q;", "semanticsInfo", "Ld3/o;", "previousSemanticsConfiguration", "b", "(Ld3/q;Ld3/o;)V", "Landroid/view/ViewStructure;", "rootViewStructure", "l", "(Landroid/view/ViewStructure;)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", "k", "(Landroid/util/SparseArray;)V", "m", "(Ld3/q;)V", "i", "", "previousSemanticsId", "j", "(Ld3/q;I)V", "h", "f", "g", "()V", "Lz1/u;", "e", "()Lz1/u;", "setPlatformAutofillManager", "(Lz1/u;)V", "Ld3/y;", "c", "Landroid/view/View;", "d", "Le3/b;", "Ljava/lang/String;", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "reusableRect", "Landroid/view/autofill/AutofillId;", "Landroid/view/autofill/AutofillId;", "rootAutofillId", "Landroidx/collection/k0;", "Landroidx/collection/k0;", "currentlyDisplayedIDs", "", "Z", "pendingAutofillCommit", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAutofillManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofillManager.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillManager\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,298:1\n91#2,5:299\n80#3:304\n80#3:305\n35#4,5:306\n*S KotlinDebug\n*F\n+ 1 AndroidAutofillManager.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillManager\n*L\n67#1:299,5\n156#1:304\n157#1:305\n159#1:306,5\n*E\n"})
public final class b extends m implements p004d3.s, d2.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private u platformAutofillManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final y semanticsOwner;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final e3.b rectManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String packageName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Rect reusableRect = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private AutofillId rootAutofillId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private k0 currentlyDisplayedIDs;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean pendingAutofillCommit;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "l", "t", "r", "b", "", "a", "(IIII)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function4<Integer, Integer, Integer, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f24636b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i6) {
            super(4);
            this.f24636b = i6;
        }

        public final void a(int i6, int i7, int i8, int i9) {
            b.this.getPlatformAutofillManager().b(b.this.view, this.f24636b, new Rect(i6, i7, i8, i9));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: z1.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "left", "top", "right", "bottom", "", "a", "(IIII)V"}, k = 3, mv = {2, 0, 0})
    static final class C0319b extends Lambda implements Function4<Integer, Integer, Integer, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p004d3.q f24638b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0319b(p004d3.q qVar) {
            super(4);
            this.f24638b = qVar;
        }

        public final void a(int i6, int i7, int i8, int i9) {
            b.this.reusableRect.set(i6, i7, i8, i9);
            b.this.getPlatformAutofillManager().d(b.this.view, this.f24638b.getSemanticsId(), b.this.reusableRect);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public b(u uVar, y yVar, View view, e3.b bVar, String str) throws KotlinNothingValueException {
        this.platformAutofillManager = uVar;
        this.semanticsOwner = yVar;
        this.view = view;
        this.rectManager = bVar;
        this.packageName = str;
        view.setImportantForAutofill(1);
        z2.a aVarA = z2.c.a(view);
        AutofillId autofillIdA = aVarA != null ? aVarA.a() : null;
        if (autofillIdA == null) {
            t2.a.c("Required value was null.");
            throw new KotlinNothingValueException();
        }
        this.rootAutofillId = autofillIdA;
        this.currentlyDisplayedIDs = new k0(0, 1, null);
    }

    @Override // d2.h
    public void a(androidx.compose.ui.focus.o previous, androidx.compose.ui.focus.o current) {
        p004d3.q qVarR;
        p004d3.o oVarB;
        p004d3.q qVarR2;
        p004d3.o oVarB2;
        if (previous != null && (qVarR2 = w2.k.r(previous)) != null && (oVarB2 = qVarR2.b()) != null && c.d(oVarB2)) {
            this.platformAutofillManager.c(this.view, qVarR2.getSemanticsId());
        }
        if (current == null || (qVarR = w2.k.r(current)) == null || (oVarB = qVarR.b()) == null || !c.d(oVarB)) {
            return;
        }
        int semanticsId = qVarR.getSemanticsId();
        this.rectManager.getRects().l(semanticsId, new a(semanticsId));
    }

    @Override // p004d3.s
    public void b(p004d3.q semanticsInfo, p004d3.o previousSemanticsConfiguration) {
        g3.e eVar;
        g3.e eVar2;
        p004d3.o oVarB = semanticsInfo.b();
        int semanticsId = semanticsInfo.getSemanticsId();
        String text = null;
        String text2 = (previousSemanticsConfiguration == null || (eVar2 = (g3.e) p004d3.p.a(previousSemanticsConfiguration, a0.f11719a.o())) == null) ? null : eVar2.getText();
        if (oVarB != null && (eVar = (g3.e) p004d3.p.a(oVarB, a0.f11719a.o())) != null) {
            text = eVar.getText();
        }
        boolean z6 = false;
        if (text2 != text) {
            if (text2 == null) {
                this.platformAutofillManager.e(this.view, semanticsId, true);
            } else if (text == null) {
                this.platformAutofillManager.e(this.view, semanticsId, false);
            } else if (Intrinsics.areEqual((q) p004d3.p.a(oVarB, a0.f11719a.c()), q.INSTANCE.a())) {
                this.platformAutofillManager.a(this.view, semanticsId, i.f24642a.b(text.toString()));
            }
        }
        boolean z7 = previousSemanticsConfiguration != null && c.e(previousSemanticsConfiguration);
        if (oVarB != null && c.e(oVarB)) {
            z6 = true;
        }
        if (z7 != z6) {
            if (z6) {
                this.currentlyDisplayedIDs.g(semanticsId);
            } else {
                this.currentlyDisplayedIDs.s(semanticsId);
            }
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final u getPlatformAutofillManager() {
        return this.platformAutofillManager;
    }

    public final void f(p004d3.q semanticsInfo) {
        if (this.currentlyDisplayedIDs.s(semanticsInfo.getSemanticsId())) {
            this.platformAutofillManager.e(this.view, semanticsInfo.getSemanticsId(), false);
        }
    }

    public final void g() {
        if (this.currentlyDisplayedIDs.c() && this.pendingAutofillCommit) {
            this.platformAutofillManager.commit();
            this.pendingAutofillCommit = false;
        }
        if (this.currentlyDisplayedIDs.d()) {
            this.pendingAutofillCommit = true;
        }
    }

    public final void h(p004d3.q semanticsInfo) {
        if (this.currentlyDisplayedIDs.s(semanticsInfo.getSemanticsId())) {
            this.platformAutofillManager.e(this.view, semanticsInfo.getSemanticsId(), false);
        }
    }

    public final void i(p004d3.q semanticsInfo) {
        p004d3.o oVarB = semanticsInfo.b();
        if (oVarB == null || !c.e(oVarB)) {
            return;
        }
        this.currentlyDisplayedIDs.g(semanticsInfo.getSemanticsId());
        this.platformAutofillManager.e(this.view, semanticsInfo.getSemanticsId(), true);
    }

    public final void j(p004d3.q semanticsInfo, int previousSemanticsId) {
        if (this.currentlyDisplayedIDs.s(previousSemanticsId)) {
            this.platformAutofillManager.e(this.view, previousSemanticsId, false);
        }
        p004d3.o oVarB = semanticsInfo.b();
        if (oVarB == null || !c.e(oVarB)) {
            return;
        }
        this.currentlyDisplayedIDs.g(semanticsInfo.getSemanticsId());
        this.platformAutofillManager.e(this.view, semanticsInfo.getSemanticsId(), true);
    }

    public final void k(SparseArray<AutofillValue> values) {
        p004d3.o oVarB;
        AccessibilityAction accessibilityAction;
        Function1 function1A;
        int size = values.size();
        for (int i6 = 0; i6 < size; i6++) {
            int iKeyAt = values.keyAt(i6);
            AutofillValue autofillValue = values.get(iKeyAt);
            i iVar = i.f24642a;
            if (iVar.e(autofillValue)) {
                p004d3.q qVarA = this.semanticsOwner.a(iKeyAt);
                if (qVarA != null && (oVarB = qVarA.b()) != null && (accessibilityAction = (AccessibilityAction) p004d3.p.a(oVarB, p004d3.n.f11821a.k())) != null && (function1A = accessibilityAction.a()) != null) {
                }
            } else if (!iVar.c(autofillValue) && !iVar.d(autofillValue)) {
                iVar.f(autofillValue);
            }
        }
    }

    public final void l(ViewStructure rootViewStructure) {
        i iVar = i.f24642a;
        p004d3.q qVarC = this.semanticsOwner.c();
        w.a(rootViewStructure, qVarC, this.rootAutofillId, this.packageName, this.rectManager);
        q0 q0VarH = b1.h(qVarC, rootViewStructure);
        while (q0VarH.h()) {
            Object objB = q0VarH.B(q0VarH._size - 1);
            Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type android.view.ViewStructure");
            ViewStructure viewStructure = (ViewStructure) objB;
            Object objB2 = q0VarH.B(q0VarH._size - 1);
            Intrinsics.checkNotNull(objB2, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
            List<p004d3.q> listI = ((p004d3.q) objB2).i();
            int size = listI.size();
            for (int i6 = 0; i6 < size; i6++) {
                p004d3.q qVar = listI.get(i6);
                if (!qVar.getIsDeactivated() && qVar.t() && qVar.u()) {
                    p004d3.o oVarB = qVar.b();
                    if (oVarB == null || !c.f(oVarB)) {
                        q0VarH.n(qVar);
                        q0VarH.n(viewStructure);
                    } else {
                        ViewStructure viewStructureG = iVar.g(viewStructure, iVar.a(viewStructure, 1));
                        w.a(viewStructureG, qVar, this.rootAutofillId, this.packageName, this.rectManager);
                        q0VarH.n(qVar);
                        q0VarH.n(viewStructureG);
                    }
                }
            }
        }
    }

    public final void m(p004d3.q semanticsInfo) {
        this.rectManager.getRects().l(semanticsInfo.getSemanticsId(), new C0319b(semanticsInfo));
    }
}
