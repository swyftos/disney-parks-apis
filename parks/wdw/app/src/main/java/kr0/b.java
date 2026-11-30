package kr0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;

/* JADX INFO: loaded from: classes10.dex */
public interface b {

    public static class a {
        private int a;
        private String b;

        public a(int i, String str) {
            this.a = i;
            this.b = str;
        }

        public String toString() {
            return EADetailsManagerImpl.OPENING_TOKEN + this.a + "] " + this.b;
        }
    }

    a a(k kVar) throws jr0.c;
}
