package n70;

import com.google.common.base.s;
import h70.m;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class a {
    private int boxBackground;
    private c calendarCategoryInformation;
    private int fontStyle;
    private boolean selectable;
    private int selectedFontStyle;
    private int selectionColor;
    private boolean selectionFilled;

    /* JADX INFO: renamed from: n70.a$a, reason: collision with other inner class name */
    public static final class C0026a {
        private c calendarCategoryInformation;
        private int boxBackground = -1;
        private int fontStyle = -1;
        private int selectedFontStyle = m.CalendarMonthSelectedDate;
        private boolean selectable = true;
        private int selectionColor = h70.c.calendar_selection_background;
        private boolean selectionFilled = false;

        public C0026a h(int i) {
            this.boxBackground = i;
            return this;
        }

        public a i() {
            return new a(this);
        }

        public C0026a j(c cVar) {
            this.calendarCategoryInformation = cVar;
            return this;
        }

        public C0026a k(int i) {
            this.fontStyle = i;
            return this;
        }

        public C0026a l(boolean z) {
            this.selectable = z;
            return this;
        }

        public C0026a m(int i) {
            this.selectedFontStyle = i;
            return this;
        }

        public C0026a n(int i) {
            this.selectionColor = i;
            return this;
        }

        public C0026a o(boolean z) {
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

    private a(C0026a c0026a) {
        s.s(c0026a.calendarCategoryInformation);
        this.calendarCategoryInformation = c0026a.calendarCategoryInformation;
        this.boxBackground = c0026a.boxBackground;
        this.fontStyle = c0026a.fontStyle;
        if (this.selectedFontStyle == -1) {
            this.selectedFontStyle = c0026a.fontStyle;
        } else {
            this.selectedFontStyle = c0026a.selectedFontStyle;
        }
        this.selectable = c0026a.selectable;
        this.selectionColor = c0026a.selectionColor;
        this.selectionFilled = c0026a.selectionFilled;
    }
}
