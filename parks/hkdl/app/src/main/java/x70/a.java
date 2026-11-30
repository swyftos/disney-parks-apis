package x70;

import com.google.common.base.p;
import j70.m;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class a {
    private int boxBackground;
    private c calendarCategoryInformation;
    private int fontStyle;
    private boolean selectable;
    private int selectedFontStyle;
    private int selectionColor;
    private boolean selectionFilled;

    /* JADX INFO: renamed from: x70.a$a, reason: collision with other inner class name */
    public static final class C0071a {
        private c calendarCategoryInformation;
        private int boxBackground = -1;
        private int fontStyle = -1;
        private int selectedFontStyle = m.CalendarMonthSelectedDate;
        private boolean selectable = true;
        private int selectionColor = j70.c.calendar_selection_background;
        private boolean selectionFilled = false;

        public C0071a h(int i) {
            this.boxBackground = i;
            return this;
        }

        public a i() {
            return new a(this);
        }

        public C0071a j(c cVar) {
            this.calendarCategoryInformation = cVar;
            return this;
        }

        public C0071a k(int i) {
            this.fontStyle = i;
            return this;
        }

        public C0071a l(boolean z) {
            this.selectable = z;
            return this;
        }

        public C0071a m(int i) {
            this.selectedFontStyle = i;
            return this;
        }

        public C0071a n(int i) {
            this.selectionColor = i;
            return this;
        }

        public C0071a o(boolean z) {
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

    private a(C0071a c0071a) {
        p.s(c0071a.calendarCategoryInformation);
        this.calendarCategoryInformation = c0071a.calendarCategoryInformation;
        this.boxBackground = c0071a.boxBackground;
        this.fontStyle = c0071a.fontStyle;
        if (this.selectedFontStyle == -1) {
            this.selectedFontStyle = c0071a.fontStyle;
        } else {
            this.selectedFontStyle = c0071a.selectedFontStyle;
        }
        this.selectable = c0071a.selectable;
        this.selectionColor = c0071a.selectionColor;
        this.selectionFilled = c0071a.selectionFilled;
    }
}
