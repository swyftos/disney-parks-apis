package cu;

import android.content.Context;
import ls.f2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class l implements com.disney.wdpro.commons.adapter.g {
    private final int headerColor;
    private final int itemCount;
    private final String title;

    public static class a {
        private int headerColor = f2.text_gray;
        private int itemCount;
        private String title;

        public l d() {
            return new l(this);
        }

        public a e(int i) {
            this.headerColor = i;
            return this;
        }

        public a f(int i) {
            this.itemCount = i;
            return this;
        }

        public a g(String str) {
            this.title = str;
            return this;
        }
    }

    public String a(Context context) {
        k70.d dVarL = new k70.d(context).l(this.title);
        dVarL.l(bp.m.e(context.getString(n2.accessibility_items_in_list), Integer.valueOf(this.itemCount)));
        return dVarL.toString();
    }

    public int b() {
        return this.headerColor;
    }

    public String c() {
        return this.title;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 16001;
    }

    private l(a aVar) {
        this.title = aVar.title;
        this.itemCount = aVar.itemCount;
        this.headerColor = aVar.headerColor;
    }
}
