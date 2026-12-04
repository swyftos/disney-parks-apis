package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.Arrays;

/* JADX INFO: compiled from: EmojiProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.i f9076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f9077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e.d f9078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f9079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f9080e;

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static final class a {
        static int a(CharSequence charSequence, int i5, int i6) {
            int length = charSequence.length();
            if (i5 < 0 || length < i5 || i6 < 0) {
                return -1;
            }
            while (true) {
                boolean z4 = false;
                while (i6 != 0) {
                    i5--;
                    if (i5 < 0) {
                        return z4 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i5);
                    if (z4) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i6--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i6--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z4 = true;
                    }
                }
                return i5;
            }
        }

        static int b(CharSequence charSequence, int i5, int i6) {
            int length = charSequence.length();
            if (i5 < 0 || length < i5 || i6 < 0) {
                return -1;
            }
            while (true) {
                boolean z4 = false;
                while (i6 != 0) {
                    if (i5 >= length) {
                        if (z4) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i5);
                    if (z4) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i6--;
                        i5++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i6--;
                        i5++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i5++;
                        z4 = true;
                    }
                }
                return i5;
            }
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9081a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m.a f9082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m.a f9083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private m.a f9084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f9085e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9086f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f9087g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f9088h;

        b(m.a aVar, boolean z4, int[] iArr) {
            this.f9082b = aVar;
            this.f9083c = aVar;
            this.f9087g = z4;
            this.f9088h = iArr;
        }

        private static boolean d(int i5) {
            return i5 == 65039;
        }

        private static boolean f(int i5) {
            return i5 == 65038;
        }

        private int g() {
            this.f9081a = 1;
            this.f9083c = this.f9082b;
            this.f9086f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f9083c.b().j() || d(this.f9085e)) {
                return true;
            }
            if (this.f9087g) {
                if (this.f9088h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f9088h, this.f9083c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i5) {
            m.a aVarA = this.f9083c.a(i5);
            int iG = 2;
            if (this.f9081a != 2) {
                if (aVarA == null) {
                    iG = g();
                } else {
                    this.f9081a = 2;
                    this.f9083c = aVarA;
                    this.f9086f = 1;
                }
            } else if (aVarA != null) {
                this.f9083c = aVarA;
                this.f9086f++;
            } else if (f(i5)) {
                iG = g();
            } else if (!d(i5)) {
                if (this.f9083c.b() != null) {
                    iG = 3;
                    if (this.f9086f != 1 || h()) {
                        this.f9084d = this.f9083c;
                        g();
                    } else {
                        iG = g();
                    }
                } else {
                    iG = g();
                }
            }
            this.f9085e = i5;
            return iG;
        }

        g b() {
            return this.f9083c.b();
        }

        g c() {
            return this.f9084d.b();
        }

        boolean e() {
            if (this.f9081a != 2 || this.f9083c.b() == null) {
                return false;
            }
            return this.f9086f > 1 || h();
        }
    }

    h(m mVar, e.i iVar, e.d dVar, boolean z4, int[] iArr) {
        this.f9076a = iVar;
        this.f9077b = mVar;
        this.f9078c = dVar;
        this.f9079d = z4;
        this.f9080e = iArr;
    }

    private void a(Spannable spannable, g gVar, int i5, int i6) {
        spannable.setSpan(this.f9076a.a(gVar), i5, i6, 33);
    }

    private static boolean b(Editable editable, KeyEvent keyEvent, boolean z4) {
        i[] iVarArr;
        if (g(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!f(selectionStart, selectionEnd) && (iVarArr = (i[]) editable.getSpans(selectionStart, selectionEnd, i.class)) != null && iVarArr.length > 0) {
            for (i iVar : iVarArr) {
                int spanStart = editable.getSpanStart(iVar);
                int spanEnd = editable.getSpanEnd(iVar);
                if ((z4 && spanStart == selectionStart) || ((!z4 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean c(InputConnection inputConnection, Editable editable, int i5, int i6, boolean z4) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i5 >= 0 && i6 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (f(selectionStart, selectionEnd)) {
                return false;
            }
            if (z4) {
                iMax = a.a(editable, selectionStart, Math.max(i5, 0));
                iMin = a.b(editable, selectionEnd, Math.max(i6, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i5, 0);
                iMin = Math.min(selectionEnd + i6, editable.length());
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

    static boolean d(Editable editable, int i5, KeyEvent keyEvent) {
        boolean zB;
        if (i5 != 67) {
            zB = i5 != 112 ? false : b(editable, keyEvent, true);
        } else {
            zB = b(editable, keyEvent, false);
        }
        if (!zB) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean e(CharSequence charSequence, int i5, int i6, g gVar) {
        if (gVar.d() == 0) {
            gVar.k(this.f9078c.a(charSequence, i5, i6, gVar.h()));
        }
        return gVar.d() == 2;
    }

    private static boolean f(int i5, int i6) {
        return i5 == -1 || i6 == -1 || i5 != i6;
    }

    private static boolean g(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    CharSequence h(CharSequence charSequence, int i5, int i6, int i7, boolean z4) {
        p pVar;
        int iCharCount;
        i[] iVarArr;
        boolean z5 = charSequence instanceof n;
        if (z5) {
            ((n) charSequence).a();
        }
        if (!z5) {
            try {
                pVar = charSequence instanceof Spannable ? new p((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i5 + (-1), i6 + 1, i.class) > i6) ? null : new p(charSequence);
            } finally {
                if (z5) {
                    ((n) charSequence).d();
                }
            }
        }
        if (pVar != null && (iVarArr = (i[]) pVar.getSpans(i5, i6, i.class)) != null && iVarArr.length > 0) {
            for (i iVar : iVarArr) {
                int spanStart = pVar.getSpanStart(iVar);
                int spanEnd = pVar.getSpanEnd(iVar);
                if (spanStart != i6) {
                    pVar.removeSpan(iVar);
                }
                i5 = Math.min(spanStart, i5);
                i6 = Math.max(spanEnd, i6);
            }
        }
        if (i5 != i6 && i5 < charSequence.length()) {
            if (i7 != Integer.MAX_VALUE && pVar != null) {
                i7 -= ((i[]) pVar.getSpans(0, pVar.length(), i.class)).length;
            }
            b bVar = new b(this.f9077b.f(), this.f9079d, this.f9080e);
            int iCodePointAt = Character.codePointAt(charSequence, i5);
            int i8 = 0;
            p pVar2 = pVar;
            loop1: while (true) {
                iCharCount = i5;
                while (true) {
                    if (i5 >= i6 || i8 >= i7) {
                        break loop1;
                    }
                    int iA = bVar.a(iCodePointAt);
                    if (iA == 1) {
                        iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                        if (iCharCount < i6) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        }
                        i5 = iCharCount;
                    } else if (iA == 2) {
                        i5 += Character.charCount(iCodePointAt);
                        if (i5 < i6) {
                            iCodePointAt = Character.codePointAt(charSequence, i5);
                        }
                    } else if (iA != 3) {
                    }
                }
                if (z4 || !e(charSequence, iCharCount, i5, bVar.c())) {
                    if (pVar2 == null) {
                        pVar2 = new p((Spannable) new SpannableString(charSequence));
                    }
                    a(pVar2, bVar.c(), iCharCount, i5);
                    i8++;
                }
            }
            if (bVar.e() && i8 < i7 && (z4 || !e(charSequence, iCharCount, i5, bVar.b()))) {
                if (pVar2 == null) {
                    pVar2 = new p(charSequence);
                }
                a(pVar2, bVar.b(), iCharCount, i5);
            }
            return pVar2 != null ? pVar2.b() : charSequence;
        }
        if (!z5) {
            return charSequence;
        }
    }
}
