package e90;

import androidx.fragment.app.Fragment;
import com.google.common.base.s;
import h80.l;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    private final Fragment fragment;
    private final int icon;
    private final String stringTitle;
    private final int title;

    public static class a {
        private Fragment fragment;
        private int icon;
        private String stringTitle;
        private int title;

        public b e() {
            s.t(Boolean.valueOf(this.title == 0 && this.icon == 0), "Tab must have a title, an icon or both.");
            return new b(this);
        }

        public a f(Fragment fragment) {
            this.fragment = fragment;
            return this;
        }

        public a g(int i) {
            this.icon = i;
            return this;
        }

        public a h(String str) {
            this.stringTitle = str;
            return this;
        }
    }

    public Fragment a() {
        return this.fragment;
    }

    public int b() {
        return this.icon;
    }

    public String c() {
        return this.stringTitle;
    }

    public int d() {
        return this.title;
    }

    private b(a aVar) {
        this.title = aVar.title != 0 ? aVar.title : l.tab_empty_title;
        this.stringTitle = aVar.stringTitle;
        this.icon = aVar.icon;
        this.fragment = aVar.fragment;
    }
}
