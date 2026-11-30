package androidx.customview.widget;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class b {

    public interface a<T> {
        void a(T t5, Rect rect);
    }

    /* JADX INFO: renamed from: androidx.customview.widget.b$b, reason: collision with other inner class name */
    public interface InterfaceC0097b<T, V> {
        V a(T t5, int i6);

        int b(T t5);
    }

    private static class c<T> implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f7570a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f7571b = new Rect();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f7572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final a<T> f7573d;

        c(boolean z5, a<T> aVar) {
            this.f7572c = z5;
            this.f7573d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t5, T t6) {
            Rect rect = this.f7570a;
            Rect rect2 = this.f7571b;
            this.f7573d.a(t5, rect);
            this.f7573d.a(t6, rect2);
            int i6 = rect.top;
            int i7 = rect2.top;
            if (i6 < i7) {
                return -1;
            }
            if (i6 > i7) {
                return 1;
            }
            int i8 = rect.left;
            int i9 = rect2.left;
            if (i8 < i9) {
                return this.f7572c ? 1 : -1;
            }
            if (i8 > i9) {
                return this.f7572c ? -1 : 1;
            }
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            int i12 = rect.right;
            int i13 = rect2.right;
            if (i12 < i13) {
                return this.f7572c ? 1 : -1;
            }
            if (i12 > i13) {
                return this.f7572c ? -1 : 1;
            }
            return 0;
        }
    }

    private static boolean a(int i6, Rect rect, Rect rect2, Rect rect3) {
        boolean zB = b(i6, rect, rect2);
        if (b(i6, rect, rect3) || !zB) {
            return false;
        }
        return !j(i6, rect, rect3) || i6 == 17 || i6 == 66 || k(i6, rect, rect2) < m(i6, rect, rect3);
    }

    private static boolean b(int i6, Rect rect, Rect rect2) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static <L, T> T c(L l6, InterfaceC0097b<L, T> interfaceC0097b, a<T> aVar, T t5, Rect rect, int i6) {
        Rect rect2 = new Rect(rect);
        if (i6 == 17) {
            rect2.offset(rect.width() + 1, 0);
        } else if (i6 == 33) {
            rect2.offset(0, rect.height() + 1);
        } else if (i6 == 66) {
            rect2.offset(-(rect.width() + 1), 0);
        } else {
            if (i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect2.offset(0, -(rect.height() + 1));
        }
        int iB = interfaceC0097b.b(l6);
        Rect rect3 = new Rect();
        T t6 = null;
        for (int i7 = 0; i7 < iB; i7++) {
            T tA = interfaceC0097b.a(l6, i7);
            if (tA != t5) {
                aVar.a(tA, rect3);
                if (h(i6, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    t6 = tA;
                }
            }
        }
        return t6;
    }

    public static <L, T> T d(L l6, InterfaceC0097b<L, T> interfaceC0097b, a<T> aVar, T t5, int i6, boolean z5, boolean z6) {
        int iB = interfaceC0097b.b(l6);
        ArrayList arrayList = new ArrayList(iB);
        for (int i7 = 0; i7 < iB; i7++) {
            arrayList.add(interfaceC0097b.a(l6, i7));
        }
        Collections.sort(arrayList, new c(z5, aVar));
        if (i6 == 1) {
            return (T) f(t5, arrayList, z6);
        }
        if (i6 == 2) {
            return (T) e(t5, arrayList, z6);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    private static <T> T e(T t5, ArrayList<T> arrayList, boolean z5) {
        int size = arrayList.size();
        int iLastIndexOf = (t5 == null ? -1 : arrayList.lastIndexOf(t5)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z5 || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    private static <T> T f(T t5, ArrayList<T> arrayList, boolean z5) {
        int size = arrayList.size();
        int iIndexOf = (t5 == null ? size : arrayList.indexOf(t5)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z5 || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    private static int g(int i6, int i7) {
        return (i6 * 13 * i6) + (i7 * i7);
    }

    private static boolean h(int i6, Rect rect, Rect rect2, Rect rect3) {
        if (!i(rect, rect2, i6)) {
            return false;
        }
        if (i(rect, rect3, i6) && !a(i6, rect, rect2, rect3)) {
            return !a(i6, rect, rect3, rect2) && g(k(i6, rect, rect2), o(i6, rect, rect2)) < g(k(i6, rect, rect3), o(i6, rect, rect3));
        }
        return true;
    }

    private static boolean i(Rect rect, Rect rect2, int i6) {
        if (i6 == 17) {
            int i7 = rect.right;
            int i8 = rect2.right;
            return (i7 > i8 || rect.left >= i8) && rect.left > rect2.left;
        }
        if (i6 == 33) {
            int i9 = rect.bottom;
            int i10 = rect2.bottom;
            return (i9 > i10 || rect.top >= i10) && rect.top > rect2.top;
        }
        if (i6 == 66) {
            int i11 = rect.left;
            int i12 = rect2.left;
            return (i11 < i12 || rect.right <= i12) && rect.right < rect2.right;
        }
        if (i6 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i13 = rect.top;
        int i14 = rect2.top;
        return (i13 < i14 || rect.bottom <= i14) && rect.bottom < rect2.bottom;
    }

    private static boolean j(int i6, Rect rect, Rect rect2) {
        if (i6 == 17) {
            return rect.left >= rect2.right;
        }
        if (i6 == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i6 == 66) {
            return rect.right <= rect2.left;
        }
        if (i6 == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    private static int k(int i6, Rect rect, Rect rect2) {
        return Math.max(0, l(i6, rect, rect2));
    }

    private static int l(int i6, Rect rect, Rect rect2) {
        int i7;
        int i8;
        if (i6 == 17) {
            i7 = rect.left;
            i8 = rect2.right;
        } else if (i6 == 33) {
            i7 = rect.top;
            i8 = rect2.bottom;
        } else if (i6 == 66) {
            i7 = rect2.left;
            i8 = rect.right;
        } else {
            if (i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i7 = rect2.top;
            i8 = rect.bottom;
        }
        return i7 - i8;
    }

    private static int m(int i6, Rect rect, Rect rect2) {
        return Math.max(1, n(i6, rect, rect2));
    }

    private static int n(int i6, Rect rect, Rect rect2) {
        int i7;
        int i8;
        if (i6 == 17) {
            i7 = rect.left;
            i8 = rect2.left;
        } else if (i6 == 33) {
            i7 = rect.top;
            i8 = rect2.top;
        } else if (i6 == 66) {
            i7 = rect2.right;
            i8 = rect.right;
        } else {
            if (i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i7 = rect2.bottom;
            i8 = rect.bottom;
        }
        return i7 - i8;
    }

    private static int o(int i6, Rect rect, Rect rect2) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }
}
