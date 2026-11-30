package n80;

import com.google.common.base.s;
import h80.m;

/* JADX INFO: loaded from: classes12.dex */
public final class a {
    private int boxBackground;
    private c calendarCategoryInformation;
    private int fontStyle;
    private boolean selectable;
    private int selectedFontStyle;
    private int selectionColor;
    private boolean selectionFilled;

    /* JADX INFO: renamed from: n80.a$a, reason: collision with other inner class name */
    public static final class C0025a {
        private c calendarCategoryInformation;
        private int boxBackground = -1;
        private int fontStyle = -1;
        private int selectedFontStyle = m.CalendarMonthSelectedDate;
        private boolean selectable = true;
        private int selectionColor = h80.c.calendar_selection_background;
        private boolean selectionFilled = false;

        public C0025a h(int i) {
            this.boxBackground = i;
            return this;
        }

        public a i() {
            return new a(this);
        }

        public C0025a j(c cVar) {
            this.calendarCategoryInformation = cVar;
            return this;
        }

        public C0025a k(int i) {
            this.fontStyle = i;
            return this;
        }

        public C0025a l(boolean z) {
            this.selectable = z;
            return this;
        }

        public C0025a m(int i) {
            this.selectedFontStyle = i;
            return this;
        }

        public C0025a n(int i) {
            this.selectionColor = i;
            return this;
        }

        public C0025a o(boolean z) {
            this.selectionFilled = z;
            return this;
        }
    }

    public int a() {
        return this.boxBackground;
    }

    public c b() {
        return this.calendarCategoryInformation;
    }

    public int c() {
        return this.fontStyle;
    }

    public int d() {
        return this.selectedFontStyle;
    }

    public int e() {
        return this.selectionColor;
    }

    public boolean f() {
        return this.selectable;
    }

    public boolean g() {
        return this.selectionFilled;
    }

    private a() {
    }

    private a(C0025a c0025a) {
        s.s(c0025a.calendarCategoryInformation);
        this.calendarCategoryInformation = c0025a.calendarCategoryInformation;
        this.boxBackground = c0025a.boxBackground;
        this.fontStyle = c0025a.fontStyle;
        if (this.selectedFontStyle == -1) {
            this.selectedFontStyle = c0025a.fontStyle;
        } else {
            this.selectedFontStyle = c0025a.selectedFontStyle;
        }
        this.selectable = c0025a.selectable;
        this.selectionColor = c0025a.selectionColor;
        this.selectionFilled = c0025a.selectionFilled;
    }
}
