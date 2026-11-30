package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.emoji2.text.e.j f7737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f7738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.emoji2.text.e.InterfaceC0104e f7739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f7741e;

    private static final class a {
        static int a(CharSequence charSequence, int i6, int i7) {
            int length = charSequence.length();
            if (i6 < 0 || length < i6 || i7 < 0) {
                return -1;
            }
            while (true) {
                boolean z5 = false;
                while (i7 != 0) {
                    i6--;
                    if (i6 < 0) {
                        return z5 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i6);
                    if (z5) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i7--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i7--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z5 = true;
                    }
                }
                return i6;
            }
        }

        static int b(CharSequence charSequence, int i6, int i7) {
            int length = charSequence.length();
            if (i6 < 0 || length < i6 || i7 < 0) {
                return -1;
            }
            while (true) {
                boolean z5 = false;
                while (i7 != 0) {
                    if (i6 >= length) {
                        if (z5) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i6);
                    if (z5) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i7--;
                        i6++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i7--;
                        i6++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i6++;
                        z5 = true;
                    }
                }
                return i6;
            }
        }
    }

    private static class b implements c<q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public q f7742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.emoji2.text.e.j f7743b;

        b(q qVar, androidx.emoji2.text.e.j jVar) {
            this.f7742a = qVar;
            this.f7743b = jVar;
        }

        @Override // androidx.emoji2.text.h.c
        public boolean a(CharSequence charSequence, int i6, int i7, o oVar) {
            if (oVar.k()) {
                return true;
            }
            if (this.f7742a == null) {
                this.f7742a = new q(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f7742a.setSpan(this.f7743b.a(oVar), i6, i7, 33);
            return true;
        }

        @Override // androidx.emoji2.text.h.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q getResult() {
            return this.f7742a;
        }
    }

    private interface c<T> {
        boolean a(CharSequence charSequence, int i6, int i7, o oVar);

        T getResult();
    }

    private static class d implements c<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7745b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7746c = -1;

        d(int i6) {
            this.f7744a = i6;
        }

        @Override // androidx.emoji2.text.h.c
        public boolean a(CharSequence charSequence, int i6, int i7, o oVar) {
            int i8 = this.f7744a;
            if (i6 > i8 || i8 >= i7) {
                return i7 <= i8;
            }
            this.f7745b = i6;
            this.f7746c = i7;
            return false;
        }

        @Override // androidx.emoji2.text.h.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d getResult() {
            return this;
        }
    }

    private static class e implements c<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7747a;

        e(String str) {
            this.f7747a = str;
        }

        @Override // androidx.emoji2.text.h.c
        public boolean a(CharSequence charSequence, int i6, int i7, o oVar) {
            if (!TextUtils.equals(charSequence.subSequence(i6, i7), this.f7747a)) {
                return true;
            }
            oVar.l(true);
            return false;
        }

        @Override // androidx.emoji2.text.h.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e getResult() {
            return this;
        }
    }

    static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7748a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m.a f7749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m.a f7750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private m.a f7751d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f7752e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f7753f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f7754g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f7755h;

        f(m.a aVar, boolean z5, int[] iArr) {
            this.f7749b = aVar;
            this.f7750c = aVar;
            this.f7754g = z5;
            this.f7755h = iArr;
        }

        private static boolean d(int i6) {
            return i6 == 65039;
        }

        private static boolean f(int i6) {
            return i6 == 65038;
        }

        private int g() {
            this.f7748a = 1;
            this.f7750c = this.f7749b;
            this.f7753f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f7750c.b().j() || d(this.f7752e)) {
                return true;
            }
            if (this.f7754g) {
                if (this.f7755h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f7755h, this.f7750c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i6) {
            m.a aVarA = this.f7750c.a(i6);
            int iG = 2;
            if (this.f7748a != 2) {
                if (aVarA == null) {
                    iG = g();
                } else {
                    this.f7748a = 2;
                    this.f7750c = aVarA;
                    this.f7753f = 1;
                }
            } else if (aVarA != null) {
                this.f7750c = aVarA;
                this.f7753f++;
            } else if (f(i6)) {
                iG = g();
            } else if (!d(i6)) {
                if (this.f7750c.b() != null) {
                    iG = 3;
                    if (this.f7753f != 1 || h()) {
                        this.f7751d = this.f7750c;
                        g();
                    } else {
                        iG = g();
                    }
                } else {
                    iG = g();
                }
            }
            this.f7752e = i6;
            return iG;
        }

        o b() {
            return this.f7750c.b();
        }

        o c() {
            return this.f7751d.b();
        }

        boolean e() {
            if (this.f7748a != 2 || this.f7750c.b() == null) {
                return false;
            }
            return this.f7753f > 1 || h();
        }
    }

    h(m mVar, androidx.emoji2.text.e.j jVar, androidx.emoji2.text.e.InterfaceC0104e interfaceC0104e, boolean z5, int[] iArr, Set<int[]> set) {
        this.f7737a = jVar;
        this.f7738b = mVar;
        this.f7739c = interfaceC0104e;
        this.f7740d = z5;
        this.f7741e = iArr;
        i(set);
    }

    private static boolean a(Editable editable, KeyEvent keyEvent, boolean z5) {
        i[] iVarArr;
        if (h(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!g(selectionStart, selectionEnd) && (iVarArr = (i[]) editable.getSpans(selectionStart, selectionEnd, i.class)) != null && iVarArr.length > 0) {
            for (i iVar : iVarArr) {
                int spanStart = editable.getSpanStart(iVar);
                int spanEnd = editable.getSpanEnd(iVar);
                if ((z5 && spanStart == selectionStart) || ((!z5 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean d(InputConnection inputConnection, Editable editable, int i6, int i7, boolean z5) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i6 >= 0 && i7 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (g(selectionStart, selectionEnd)) {
                return false;
            }
            if (z5) {
                iMax = a.a(editable, selectionStart, Math.max(i6, 0));
                iMin = a.b(editable, selectionEnd, Math.max(i7, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i6, 0);
                iMin = Math.min(selectionEnd + i7, editable.length());
            }
            i[] iVarArr = (i[]) editable.getSpans(iMax, iMin, i.class);
            if (iVarArr != null && iVarArr.length > 0) {
                for (i iVar : iVarArr) {
                    int spanStart = editable.getSpanStart(iVar);
                    int spanEnd = editable.getSpanEnd(iVar);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean e(Editable editable, int i6, KeyEvent keyEvent) {
        boolean zA;
        if (i6 != 67) {
            zA = i6 != 112 ? false : a(editable, keyEvent, true);
        } else {
            zA = a(editable, keyEvent, false);
        }
        if (!zA) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean f(CharSequence charSequence, int i6, int i7, o oVar) {
        if (oVar.d() == 0) {
            oVar.m(this.f7739c.a(charSequence, i6, i7, oVar.h()));
        }
        return oVar.d() == 2;
    }

    private static boolean g(int i6, int i7) {
        return i6 == -1 || i7 == -1 || i6 != i7;
    }

    private static boolean h(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    private void i(Set<int[]> set) {
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr : set) {
            String str = new String(iArr, 0, iArr.length);
            k(str, 0, str.length(), 1, true, new e(str));
        }
    }

    private <T> T k(CharSequence charSequence, int i6, int i7, int i8, boolean z5, c<T> cVar) {
        int iCharCount;
        f fVar = new f(this.f7738b.f(), this.f7740d, this.f7741e);
        int i9 = 0;
        boolean zA = true;
        int iCodePointAt = Character.codePointAt(charSequence, i6);
        loop0: while (true) {
            iCharCount = i6;
            while (true) {
                if (i6 >= i7 || i9 >= i8 || !zA) {
                    break loop0;
                }
                int iA = fVar.a(iCodePointAt);
                if (iA == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i7) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i6 = iCharCount;
                } else if (iA == 2) {
                    i6 += Character.charCount(iCodePointAt);
                    if (i6 < i7) {
                        iCodePointAt = Character.codePointAt(charSequence, i6);
                    }
                } else if (iA != 3) {
                }
            }
            if (z5 || !f(charSequence, iCharCount, i6, fVar.c())) {
                zA = cVar.a(charSequence, iCharCount, i6, fVar.c());
                i9++;
            }
        }
        if (fVar.e() && i9 < i8 && zA && (z5 || !f(charSequence, iCharCount, i6, fVar.b()))) {
            cVar.a(charSequence, iCharCount, i6, fVar.b());
        }
        return cVar.getResult();
    }

    int b(CharSequence charSequence, int i6) {
        if (i6 < 0 || i6 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            i[] iVarArr = (i[]) spanned.getSpans(i6, i6 + 1, i.class);
            if (iVarArr.length > 0) {
                return spanned.getSpanEnd(iVarArr[0]);
            }
        }
        return ((d) k(charSequence, Math.max(0, i6 - 16), Math.min(charSequence.length(), i6 + 16), Integer.MAX_VALUE, true, new d(i6))).f7746c;
    }

    int c(CharSequence charSequence, int i6) {
        if (i6 < 0 || i6 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            i[] iVarArr = (i[]) spanned.getSpans(i6, i6 + 1, i.class);
            if (iVarArr.length > 0) {
                return spanned.getSpanStart(iVarArr[0]);
            }
        }
        return ((d) k(charSequence, Math.max(0, i6 - 16), Math.min(charSequence.length(), i6 + 16), Integer.MAX_VALUE, true, new d(i6))).f7745b;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    CharSequence j(CharSequence charSequence, int i6, int i7, int i8, boolean z5) throws Throwable {
        q qVar;
        CharSequence charSequence2;
        Throwable th;
        int i9;
        int i10;
        n nVar;
        i[] iVarArr;
        int i11;
        int spanStart;
        boolean z6 = charSequence instanceof n;
        if (z6) {
            ((n) charSequence).a();
        }
        if (z6) {
            qVar = new q((Spannable) charSequence);
            if (qVar != null) {
                for (i iVar : iVarArr) {
                    spanStart = qVar.getSpanStart(iVar);
                    int spanEnd = qVar.getSpanEnd(iVar);
                    if (spanStart != i7) {
                        qVar.removeSpan(iVar);
                    }
                    i6 = Math.min(spanStart, i6);
                    i7 = Math.max(spanEnd, i7);
                }
            }
            i9 = i6;
            i10 = i7;
            if (i9 == i10) {
                charSequence2 = charSequence;
                if (!z6) {
                    return charSequence2;
                }
                nVar = (n) charSequence2;
                nVar.d();
            } else {
                charSequence2 = charSequence;
                if (!z6) {
                    return charSequence2;
                }
                nVar = (n) charSequence2;
                nVar.d();
            }
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    qVar = new q((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z6) {
                        throw th;
                    }
                    ((n) charSequence2).d();
                    throw th;
                }
            } else {
                qVar = (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i6 + (-1), i7 + 1, i.class) > i7) ? null : new q(charSequence);
            }
            if (qVar != null && (iVarArr = (i[]) qVar.getSpans(i6, i7, i.class)) != null && iVarArr.length > 0) {
                while (i11 < r5) {
                    spanStart = qVar.getSpanStart(iVar);
                    int spanEnd2 = qVar.getSpanEnd(iVar);
                    if (spanStart != i7) {
                        qVar.removeSpan(iVar);
                    }
                    i6 = Math.min(spanStart, i6);
                    i7 = Math.max(spanEnd2, i7);
                }
            }
            i9 = i6;
            i10 = i7;
            if (i9 == i10 && i9 < charSequence.length()) {
                if (i8 != Integer.MAX_VALUE && qVar != null) {
                    i8 -= ((i[]) qVar.getSpans(0, qVar.length(), i.class)).length;
                }
                charSequence2 = charSequence;
                try {
                    q qVar2 = (q) k(charSequence2, i9, i10, i8, z5, new b(qVar, this.f7737a));
                    if (qVar2 == null) {
                        if (z6) {
                            nVar = (n) charSequence2;
                        }
                        return charSequence2;
                    }
                    Spannable spannableB = qVar2.b();
                    if (z6) {
                        ((n) charSequence2).d();
                    }
                    return spannableB;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z6) {
                        throw th;
                    }
                    ((n) charSequence2).d();
                    throw th;
                }
            }
            charSequence2 = charSequence;
            if (!z6) {
                return charSequence2;
            }
            nVar = (n) charSequence2;
            nVar.d();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z6) {
            throw th;
        }
        ((n) charSequence2).d();
        throw th;
    }
}
