package uj0;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.x2;
import com.salesforce.android.smi.network.data.domain.prechat.FormField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatFieldType;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListField;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import d0.w0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.w;
import n1.w3;
import n1.z4;
import o3.l0;
import o3.t;
import o3.u;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.l2;
import p0.m2;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a7\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a7\u0010\u0018\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;", "visibleFields", "", "displayValidationErrors", "Luj0/q;", "viewMode", "", "o", "(Landroidx/compose/ui/e;Ljava/util/List;ZLuj0/q;Ln1/m;II)V", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "termsAndConditions", "q", "(Luj0/q;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;ZLn1/m;I)V", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "h", "(Luj0/q;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;ZLjava/util/List;Ln1/m;I)V", "field", "Lo3/t;", "imeAction", "Lp0/m2;", "keyboardActions", "m", "(Luj0/q;ZLcom/salesforce/android/smi/network/data/domain/prechat/FormField;ILp0/m2;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreChatContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatContainerKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,176:1\n87#2:177\n84#2,9:178\n94#2:240\n87#2:241\n83#2,10:242\n94#2:282\n80#3,6:187\n87#3,3:202\n90#3,2:211\n94#3:239\n80#3,6:252\n87#3,3:267\n90#3,2:276\n94#3:281\n391#4,9:193\n400#4:213\n401#4,2:237\n391#4,9:258\n400#4,3:278\n4360#5,6:205\n4360#5,6:270\n808#6,11:214\n808#6,11:225\n1056#6:236\n75#7:283\n1282#8,6:284\n204#9,13:290\n*S KotlinDebug\n*F\n+ 1 PreChatContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatContainerKt\n*L\n38#1:177\n38#1:178,9\n38#1:240\n59#1:241\n59#1:242,10\n59#1:282\n38#1:187,6\n38#1:202,3\n38#1:211,2\n38#1:239\n59#1:252,6\n59#1:267,3\n59#1:276,2\n59#1:281\n38#1:193,9\n38#1:213\n38#1:237,2\n59#1:258,9\n59#1:278,3\n38#1:205,6\n59#1:270,6\n43#1:214,11\n44#1:225,11\n44#1:236\n83#1:283\n90#1:284,6\n95#1:290,13\n*E\n"})
public final class h {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function1<l2, Unit> {
        final /* synthetic */ g2.i a;

        a(g2.i iVar) {
            this.a = iVar;
        }

        public final void a(l2 l2Var) {
            Intrinsics.checkNotNullParameter(l2Var, "$this$KeyboardActions");
            g2.i.k(this.a, false, 1, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((l2) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function1<l2, Unit> {
        final /* synthetic */ g2.i a;

        b(g2.i iVar) {
            this.a = iVar;
        }

        public final void a(l2 l2Var) {
            Intrinsics.checkNotNullParameter(l2Var, "$this$KeyboardActions");
            this.a.o(androidx.compose.ui.focus.d.b.a());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((l2) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$3\n+ 2 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$1\n*L\n1#1,213:1\n207#2:214\n*E\n"})
    public static final class c implements Function1<Integer, Object> {
        final /* synthetic */ List a;

        public c(List list) {
            this.a = list;
        }

        public final Object a(int i) {
            this.a.get(i);
            return null;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n+ 2 PreChatContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatContainerKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,216:1\n96#2,11:217\n108#2,2:240\n1282#3,6:228\n1282#3,6:234\n*S KotlinDebug\n*F\n+ 1 PreChatContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatContainerKt\n*L\n106#1:228,6\n105#1:234,6\n*E\n"})
    public static final class d implements Function4<i0.h, Integer, n1.m, Integer, Unit> {
        final /* synthetic */ List a;
        final /* synthetic */ List b;
        final /* synthetic */ g2.i c;
        final /* synthetic */ q d;
        final /* synthetic */ boolean e;

        public d(List list, List list2, g2.i iVar, q qVar, boolean z) {
            this.a = list;
            this.b = list2;
            this.c = iVar;
            this.d = qVar;
            this.e = z;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(i0.h hVar, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
            int i3;
            if ((i2 & 6) == 0) {
                i3 = i2 | (mVar.changed(hVar) ? 4 : 2);
            } else {
                i3 = i2;
            }
            if ((i2 & 48) == 0) {
                i3 |= mVar.w(i) ? 32 : 16;
            }
            if (!mVar.e((i3 & 147) != 146, i3 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            PreChatField preChatField = (PreChatField) this.a.get(i);
            mVar.s(838212911);
            int iB = i == CollectionsKt.getLastIndex(this.b) ? t.b.b() : t.b.d();
            boolean zP = mVar.P(this.c);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new a(this.c);
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            boolean zP2 = mVar.P(this.c);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new b(this.c);
                mVar.G(objN2);
            }
            h.m(this.d, this.e, preChatField, iB, new m2(function1, (Function1) null, (Function1) objN2, (Function1) null, (Function1) null, (Function1) null, 58, (DefaultConstructorMarker) null), mVar, 0);
            mVar.q();
            if (w.P()) {
                w.X();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
            a((i0.h) obj, ((Number) obj2).intValue(), (n1.m) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 PreChatContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/PreChatContainerKt\n*L\n1#1,328:1\n44#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((PreChatField) t).getOrder()), Integer.valueOf(((PreChatField) t2).getOrder()));
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class f {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PreChatFieldType.values().length];
            try {
                iArr[PreChatFieldType.Email.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreChatFieldType.Text.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PreChatFieldType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PreChatFieldType.Phone.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PreChatFieldType.ChoiceList.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PreChatFieldType.Checkbox.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    private static final void h(final q qVar, final TermsAndConditions termsAndConditions, final boolean z, final List<? extends PreChatField> list, n1.m mVar, final int i) {
        int i2;
        final boolean z2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-1073490056);
        if ((i & 6) == 0) {
            i2 = (mVarA.w(qVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(termsAndConditions) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            z2 = z;
            i2 |= mVarA.t(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(list) ? NewHope.SENDB_BYTES : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (w.P()) {
                w.Y(-1073490056, i2, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.LazyColumnLayout (PreChatContainer.kt:81)");
            }
            final g2.i iVar = (g2.i) mVarA.l(g1.g());
            androidx.compose.ui.e eVarN = p2.n(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), zj0.a.c.a.e());
            boolean zP = ((i2 & 14) == 4) | mVarA.P(list) | mVarA.P(iVar) | ((i2 & 896) == 256) | mVarA.P(termsAndConditions);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                Function1 function1 = new Function1() { // from class: uj0.c
                    public final Object invoke(Object obj) {
                        return h.i(list, termsAndConditions, qVar, iVar, z2, (LazyListScope) obj);
                    }
                };
                mVarA.G(function1);
                objN = function1;
            }
            mVar2 = mVarA;
            LazyDslKt.LazyColumn(eVarN, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVar2, 6, 510);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: uj0.d
                public final Object invoke(Object obj, Object obj2) {
                    return h.l(qVar, termsAndConditions, z, list, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(List list, final TermsAndConditions termsAndConditions, final q qVar, g2.i iVar, final boolean z, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v.c(1297968205, true, new Function3() { // from class: uj0.e
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return h.j(qVar, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        lazyListScope.items(list.size(), (Function1) null, new c(list), v.c(2039820996, true, new d(list, list, iVar, qVar, z)));
        if (termsAndConditions != null) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, v.c(438488708, true, new Function3() { // from class: uj0.f
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return h.k(termsAndConditions, qVar, z, (i0.h) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit j(q qVar, i0.h hVar, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(1297968205, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.LazyColumnLayout.<anonymous>.<anonymous>.<anonymous> (PreChatContainer.kt:91)");
            }
            vj0.t.c(qVar, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(TermsAndConditions termsAndConditions, q qVar, boolean z, i0.h hVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(438488708, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.LazyColumnLayout.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PreChatContainer.kt:112)");
            }
            wj0.t.e(null, termsAndConditions, qVar == q.SubmissionReceipt, z, mVar, 0, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(q qVar, TermsAndConditions termsAndConditions, boolean z, List list, int i, n1.m mVar, int i2) {
        h(qVar, termsAndConditions, z, list, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void m(final q qVar, final boolean z, final FormField formField, final int i, final m2 m2Var, n1.m mVar, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        int i4;
        m2 m2Var2;
        n1.m mVarA = mVar.A(-809863719);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.w(qVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(formField) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 = i;
            i3 |= mVarA.w(i4) ? NewHope.SENDB_BYTES : 1024;
        } else {
            i4 = i;
        }
        if ((i2 & 24576) == 0) {
            m2Var2 = m2Var;
            i3 |= mVarA.changed(m2Var2) ? 16384 : 8192;
        } else {
            m2Var2 = m2Var;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            if (w.P()) {
                w.Y(-809863719, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatFieldItem (PreChatContainer.kt:129)");
            }
            if (formField instanceof ChoiceListField) {
                mVarA.s(-1818498910);
                wj0.h.f(null, qVar == q.SubmissionReceipt, (ChoiceListField) formField, z, u.c(u.g.a(), false, 0, false, xj0.a.c((PreChatField) formField), i4, (l0) null, (q3.e) null, 103, (Object) null), mVarA, (i3 & 896) | ((i3 << 6) & 7168), 1);
                mVarA = mVarA;
                mVarA.q();
            } else {
                if (formField instanceof PreChatField) {
                    mVarA.s(-1818013388);
                    PreChatField preChatField = (PreChatField) formField;
                    switch (f.a[preChatField.getType().ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            mVarA.s(-889922255);
                            wj0.o.g(null, preChatField, qVar == q.SubmissionReceipt, z, m2Var2, u.c(u.g.a(), true, 0, false, xj0.a.c(preChatField), i, (l0) null, (q3.e) null, 102, (Object) null), mVarA, ((i3 >> 3) & 112) | ((i3 << 6) & 7168) | (i3 & 57344), 1);
                            mVarA = mVarA;
                            mVarA.q();
                            break;
                        case 6:
                            mVarA.s(-889901266);
                            wj0.b.b(null, preChatField, qVar == q.SubmissionReceipt, z, mVarA, ((i3 >> 3) & 112) | ((i3 << 6) & 7168), 1);
                            mVarA.q();
                            break;
                        default:
                            mVarA.s(-889929586);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    mVarA.s(-1823414487);
                }
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: uj0.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.n(qVar, z, formField, i, m2Var, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit n(q qVar, boolean z, FormField formField, int i, m2 m2Var, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        m(qVar, z, formField, i, m2Var, mVar, b3.a(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void o(@Nullable androidx.compose.ui.e eVar, @NotNull final List<? extends FormField> list, final boolean z, @NotNull final q qVar, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(list, "visibleFields");
        Intrinsics.checkNotNullParameter(qVar, "viewMode");
        n1.m mVarA = mVar.A(1370172001);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(list) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.t(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.w(qVar.ordinal()) ? NewHope.SENDB_BYTES : 1024;
        }
        boolean z2 = false;
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(1370172001, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.PreChatFormContainer (PreChatContainer.kt:36)");
            }
            androidx.compose.ui.e eVarN = p2.n(i3.f(eVar4, 0.0f, 1, (Object) null), zj0.a.c.a.b());
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarN);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g0 g0Var = g0.a;
            List<? extends FormField> list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (obj instanceof TermsAndConditions) {
                    arrayList.add(obj);
                }
            }
            TermsAndConditions termsAndConditions = (TermsAndConditions) CollectionsKt.firstOrNull(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof PreChatField) {
                    arrayList2.add(obj2);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList2, new e());
            if (list.size() == 1 && termsAndConditions != null) {
                z2 = true;
            }
            if (z2) {
                mVarA.s(1072765728);
                q(qVar, termsAndConditions, z, mVarA, ((i3 >> 9) & 14) | (i3 & 896));
                mVarA.q();
            } else {
                if (z2) {
                    mVarA.s(1072762839);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(1072768781);
                h(qVar, termsAndConditions, z, listSortedWith, mVarA, (i3 & 896) | ((i3 >> 9) & 14));
                mVarA.q();
            }
            mVarA.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: uj0.a
                public final Object invoke(Object obj3, Object obj4) {
                    return h.p(eVar3, list, z, qVar, i, i2, (n1.m) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit p(androidx.compose.ui.e eVar, List list, boolean z, q qVar, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        o(eVar, list, z, qVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void q(final q qVar, final TermsAndConditions termsAndConditions, final boolean z, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(-881988522);
        if ((i & 6) == 0) {
            i2 = (mVarA.w(qVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(termsAndConditions) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(-881988522, i2, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.StaticColumnLayout (PreChatContainer.kt:57)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            vj0.t.c(qVar, mVarA, i2 & 14);
            l3.a(f0.c(g0Var, x2.a(aVar, "TERMS_ONLY_SPACER"), 1.0f, false, 2, (Object) null), mVarA, 0);
            wj0.t.e(aVar, termsAndConditions, qVar == q.SubmissionReceipt, z, mVarA, (i2 & 112) | 6 | ((i2 << 3) & 7168), 0);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: uj0.b
                public final Object invoke(Object obj, Object obj2) {
                    return h.r(qVar, termsAndConditions, z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit r(q qVar, TermsAndConditions termsAndConditions, boolean z, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        q(qVar, termsAndConditions, z, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
